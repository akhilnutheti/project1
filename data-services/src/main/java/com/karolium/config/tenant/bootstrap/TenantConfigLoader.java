package com.karolium.config.tenant.bootstrap;
/*
    TenantConfigLoader: This class loads all the configuration details of
        tenants that are shared in the pod.
        Reads the tenants from base64 env variable
        retrieves the secret for each tenant and
        creates hikari connection pool
 */

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;

import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.karolium.config.tenant.config.TenantConfig;
import com.karolium.config.tenant.config.TenantConfigProperties;
import com.karolium.config.tenant.config.TenantConfigRegistry;
import com.karolium.config.tenant.datasource.TenantDataSourceRegistry;
import com.karolium.config.tenant.datasource.TenantRoutingDataSource;
import com.karolium.config.tenant.persistence.TenantEMFRegistry;
import com.karolium.config.tenant.persistence.TenantSessionFactoryRegistry;
import com.karolium.config.tenant.secrets.config.TenantSecrets;
import com.karolium.config.tenant.secrets.impl.TenantSecretsService;
import com.karolium.util.logging.CustomLogger;

import jakarta.annotation.PostConstruct;

@Component
@Order(1)
public class TenantConfigLoader implements ApplicationRunner {

    private final CustomLogger logger = new CustomLogger(TenantConfigLoader.class);

    @Autowired
    TenantDataSourceRegistry poolRegistry;

    @Autowired
    TenantEMFRegistry emfRegistry;

    @Autowired
    TenantSessionFactoryRegistry sessionFactoryRegistry;

    @Autowired
    TenantConfigProperties tenantConfigs;

    @Autowired
    TenantRoutingDataSource routingDataSource;

    @Autowired
    TenantSecretsService tenantSecretsService;

    private final Set<String> servingTenants = ConcurrentHashMap.newKeySet();

    private final TenantConfigRegistry registry;

    public TenantConfigLoader(TenantConfigRegistry registry) {
        this.registry = registry;
    }

    @Override
    public void run(ApplicationArguments args) {
        registry.loadAllTenants()
                .subscribe(
                        null,
                        ex -> logger.error("Tenant loading failed", ex),
                        () -> logger.info("All tenant configs loaded")
                );
    }

    @PostConstruct
    @EventListener(ApplicationReadyEvent.class)
    @Order(1)
    public void loadAllTenants(){

        CompletableFuture
                .allOf(tenantConfigs.getTenantConfigs().stream()
                        .map(config ->
                                CompletableFuture.runAsync(() -> {
                                            try {
                                                loadTenant(config);
                                            } catch (ParseException e) {
                                                throw new RuntimeException(e);
                                            }
                                        },
                                        Executors.newFixedThreadPool(5))
                        )
                        .toList().toArray(new CompletableFuture[0]))
                .join();   // explicit wait
        //TODO Log all tenants configured

        //refresh once, AFTER all pools loaded
        //routingDataSource.refresh();

    }

    public void loadTenant(TenantConfig config) throws ParseException {
        TenantSecrets secretConfig = loadSecretsFromVault(config);
        CompletableFuture.allOf(
                CompletableFuture.runAsync(() -> {
                    try {
                        this.configureDatabase(config,secretConfig);
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }
                })
                    .thenRunAsync(()->this.configureEMF(config,secretConfig))
                    .thenRunAsync(()->this.configureSessionFactory(config, secretConfig))

                //CompletableFuture.runAsync(() -> this.configureCache(config,secretConfig)),
                //CompletableFuture.runAsync(() -> this.configureServicerBus(config,secretConfig))
        ).join();
        markServingForTenant(config);
    }

    public void markServingForTenant(TenantConfig tenantConfig) {
        servingTenants.add(tenantConfig.getTenantId());
        logger.info("Tenant [{}] marked as SERVING", tenantConfig.getTenantId());
    }

    public boolean isServing(String tenantId) {
        return servingTenants.contains(tenantId);
    }

    public int servingCount() {
        return servingTenants.size();
    }

    public void unmarkServingForTenant(String tenantId) {
        servingTenants.remove(tenantId);
    }

    private void configureServicerBus(TenantConfig config, TenantSecrets secretConfig) {
    }

    private void configureCache(TenantConfig config, TenantSecrets secretConfig) {
    }

    private void configureDatabase(TenantConfig config, TenantSecrets secretConfig) throws ParseException {
        poolRegistry.register(config, secretConfig);
    }

    private void configureEMF(TenantConfig config, TenantSecrets secretConfig) {
        emfRegistry.registerEMF(secretConfig.getDbSchemaName(),
                poolRegistry.get(config.getTenantId()), config.getTenantId());
    }

    private void configureSessionFactory(TenantConfig config, TenantSecrets secretConfig) {
        sessionFactoryRegistry.registerSessionFactory(config.getTenantId(), secretConfig.getDbSchemaName(), poolRegistry.get(config.getTenantId()));
    }

    private TenantSecrets loadSecretsFromVault(TenantConfig config) throws ParseException {
        return tenantSecretsService.resolve(config);
    }
}
