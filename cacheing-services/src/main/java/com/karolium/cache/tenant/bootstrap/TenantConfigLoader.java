package com.karolium.cache.tenant.bootstrap;
/*
    TenantConfigLoader: This class loads all the configuration details of
        tenants that are shared in the pod.
        Reads the tenants from base64 env variable
        retrieves the secret for each tenant and
        creates redis connection pool
 */
import com.karolium.cache.tenant.config.TenantConfig;
import com.karolium.cache.config.CoreRedisCacheConfig;
import com.karolium.cache.logging.CustomLogger;
import com.karolium.cache.tenant.config.TenantConfigRegistry;
import com.karolium.cache.tenant.secrets.impl.TenantSecretsService;

import com.karolium.cache.tenant.secrets.config.TenantSecrets;

import com.karolium.cache.tenant.config.TenantConfigProperties;
import jakarta.annotation.PostConstruct;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;

@Component
@Order(1)
public class TenantConfigLoader implements ApplicationRunner {

    private final CustomLogger logger = new CustomLogger(TenantConfigLoader.class);

    @Autowired
    CoreRedisCacheConfig coreRedisCacheConfig;

    @Autowired
    TenantConfigProperties tenantConfigs;

    @Autowired
    TenantSecretsService tenantSecretsService;

    private final Set<String> servingTenants = ConcurrentHashMap.newKeySet();

    ConcurrentMap<Object, RedisConnectionFactory> factories =
            new ConcurrentHashMap<Object, RedisConnectionFactory>();

    public ConcurrentMap<Object, RedisConnectionFactory> getFactory(){
        return factories;
    }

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
        factories.clear();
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
                CompletableFuture.runAsync(() -> this.configureCache(config,secretConfig))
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


    private void configureCache(TenantConfig config, TenantSecrets secretConfig) {
        factories.put(config.getTenantId(),coreRedisCacheConfig.createFactory(config,secretConfig));
    }


    private TenantSecrets loadSecretsFromVault(TenantConfig config) throws ParseException {
        return tenantSecretsService.resolve(config);
    }
}
