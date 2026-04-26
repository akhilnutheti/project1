package com.karolium.amqp.tenant.bootstrap;
/*
    TenantConfigLoader: This class loads all the configuration details of
        tenants that are shared in the pod.
        Reads the tenants from base64 env variable
        retrieves the secret for each tenant and
        creates redis connection pool
 */
import com.karolium.amqp.tenant.config.TenantConfig;
import com.karolium.amqp.logging.CustomLogger;
import com.karolium.amqp.tenant.config.TenantConfigRegistry;
import com.karolium.amqp.tenant.secrets.impl.TenantSecretsService;

import com.karolium.amqp.tenant.secrets.config.TenantSecrets;

import com.karolium.amqp.tenant.config.TenantConfigProperties;
import lombok.Getter;
import org.json.simple.parser.ParseException;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListenerConfigurer;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerEndpoint;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.RabbitListenerEndpointRegistrar;
import org.springframework.amqp.rabbit.listener.RabbitListenerEndpointRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;

@Component
public class TenantConfigLoader implements ApplicationRunner {

    private final CustomLogger logger = new CustomLogger(TenantConfigLoader.class);

    @Autowired
    TenantConfigProperties tenantConfigs;

    @Autowired
    TenantSecretsService tenantSecretsService;

    private final Set<String> servingTenants = ConcurrentHashMap.newKeySet();

    ConcurrentMap<Object, ConnectionFactory> factories =
            new ConcurrentHashMap<>();

    public ConcurrentMap<Object, ConnectionFactory> getFactory(){
        return factories;
    }

    private final TenantConfigRegistry registry;

    // Broker name -> ConnectionFactory / Admin / ContainerFactory / Template
    @Getter
    private final Map<String, CachingConnectionFactory> connectionFactories = new ConcurrentHashMap<>();
    @Getter
    private final Map<String, RabbitAdmin> admins = new ConcurrentHashMap<>();
    @Getter
    private final Map<String, SimpleRabbitListenerContainerFactory> containerFactories = new ConcurrentHashMap<>();
    @Getter
    private final Map<String, RabbitTemplate> templates = new ConcurrentHashMap<>();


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


    }

    public void loadTenant(TenantConfig config) throws ParseException {
        TenantSecrets secretConfig = loadSecretsFromVault(config);
        CompletableFuture.allOf(
                CompletableFuture.runAsync(() -> this.configureServiceBus(config,secretConfig))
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


    private void configureServiceBus(TenantConfig config, TenantSecrets secretConfig) {
        factories.put(config.getTenantId(),createFactory(config,secretConfig));
    }

    /* ============================================================
       Factory Creation
       ============================================================ */

    public CachingConnectionFactory createFactory(TenantConfig cfg, TenantSecrets secretConfig) {

        try {

            CachingConnectionFactory factory =
                    new CachingConnectionFactory();

            factory.setHost(secretConfig.getHost());

            factory.setPort(secretConfig.getPort());

            factory.setUsername(secretConfig.getUsername());

            factory.setPassword(secretConfig.getPassword());
/*
            factory.setVirtualHost(vaultService.retrieveSecret(
                    BaseConstants.RABBITMQ_VHOST,
                    secretNamePrefix,
                    accessKey,
                    secretKey));
*/

            // AWS / TLS
            factory.getRabbitConnectionFactory().useSslProtocol();

            // Performance tuning
            factory.setChannelCacheSize(25);
            factory.setConnectionTimeout(30_000);

            factory.setConnectionNameStrategy(
                    cf -> cfg.getTenantId());
            RabbitAdmin admin = new RabbitAdmin(factory);
            // Admin is the mechanism Spring AMQP uses to declare exchanges/queues/bindings on a broker. 2

            SimpleRabbitListenerContainerFactory lcf = new SimpleRabbitListenerContainerFactory();
            lcf.setConnectionFactory(factory);

            RabbitTemplate template = new RabbitTemplate(factory);
            connectionFactories.put(cfg.getTenantId(), factory);
            admins.put(cfg.getTenantId(), admin);
            containerFactories.put(cfg.getNamespaceName(), lcf);
            templates.put(cfg.getTenantId(), template);
            return factory;

        } catch (NoSuchAlgorithmException |
                 KeyManagementException ex) {

            throw new IllegalStateException(
                    "Failed to create RabbitMQ factory for tenant "
                            + cfg.getTenantId(),
                    ex
            );
        }
    }

    public TenantSecrets loadSecretsFromVault(TenantConfig config) throws ParseException {
        return tenantSecretsService.resolve(config);
    }



}
