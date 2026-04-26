package com.karolium.amqp.config;

import com.karolium.amqp.config.factory.RabbitRoutingConnectionFactory;
import com.karolium.amqp.logging.CustomLogger;
import com.karolium.amqp.model.JsonRpcRabbitMessage;
import com.karolium.amqp.service.MessageListener;
import com.karolium.amqp.service.impl.GenericQueueMessageListener;
import com.karolium.amqp.tenant.bootstrap.TenantConfigLoader;
import com.karolium.amqp.tenant.config.TenantConfig;
import com.karolium.amqp.tenant.config.TenantConfigProperties;
import org.json.simple.parser.ParseException;
import org.slf4j.MDC;
import org.springframework.amqp.AmqpAuthenticationException;
import org.springframework.amqp.AmqpIOException;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.annotation.RabbitListenerConfigurer;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerEndpoint;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.RabbitListenerEndpointRegistrar;
import org.springframework.amqp.rabbit.listener.RabbitListenerEndpointRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.retry.RetryCallback;
import org.springframework.retry.RetryContext;
import org.springframework.retry.RetryListener;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.support.RetryTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

@Configuration
@EnableRabbit
public class RabbitMQConfig  implements RabbitListenerConfigurer{
    private final CustomLogger logger =
            new CustomLogger(RabbitMQConfig.class);

    @Autowired
    TenantConfigLoader tenantConfigLoader;

    @Autowired
    TenantConfigProperties tenantConfigs;
    @Autowired
    private RabbitListenerEndpointRegistry registry;

    private final RabbitListenerEndpointRegistry rabbitListenerEndpointRegistry =
            new RabbitListenerEndpointRegistry();

    @Bean
    public RabbitRoutingConnectionFactory routingConnectionFactory() {
        RabbitRoutingConnectionFactory routingFactory = new RabbitRoutingConnectionFactory();

        Map<Object, ConnectionFactory> targetFactories = new HashMap<>();

        tenantConfigLoader.loadAllTenants();

        routingFactory.setTargetConnectionFactories(tenantConfigLoader.getFactory());

        try {
            routingFactory.afterPropertiesSet();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            logger.error("Exception occurred during after PropertiesSet");
        }
        return routingFactory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory routingConnectionFactory) {
        RabbitTemplate template =
                new RabbitTemplate(routingConnectionFactory);
        RetryTemplate retryTemplate = new RetryTemplate();
        // 1. Define backoff (don't hammer the server)
        ExponentialBackOffPolicy backOffPolicy = new ExponentialBackOffPolicy();
        backOffPolicy.setInitialInterval(500);
        retryTemplate.setBackOffPolicy(backOffPolicy);

        // 2. Add a Listener to reset factory on failure
        retryTemplate.registerListener(new RetryListener() {
            @Override
            public <T, E extends Throwable> void onError(RetryContext context, RetryCallback<T, E> callback, Throwable throwable) {
                if (throwable instanceof AmqpAuthenticationException
                        || throwable instanceof AmqpIOException) {
                    logger.warn("Auth failure detected, resetting connection factory...");
                    routingConnectionFactory();
                }
            }
        });

        //template.setRetryTemplate(retryTemplate);

        template.setMandatory(true);

        return template;
    }

    // Accessors you can inject/use elsewhere
    public RabbitTemplate rabbitTemplate(String brokerName) {
        return tenantConfigLoader.getTemplates().get(brokerName);
    }

    public ConnectionFactory connectionFactory(String brokerName) {
        return tenantConfigLoader.getConnectionFactories().get(brokerName);
    }

    public SimpleRabbitListenerContainerFactory containerFactory(String brokerName) {
        return tenantConfigLoader.getContainerFactories().get(brokerName);
    }

    public RabbitAdmin rabbitAdmin(String brokerName) {
        return tenantConfigLoader.getAdmins().get(brokerName);
    }
    // Expose registry for dynamic endpoint registration
    public RabbitListenerEndpointRegistry rabbitListenerEndpointRegistry() {
        return this.rabbitListenerEndpointRegistry;
    }



    /**
     * Dynamic listener registration (no @RabbitListener annotations needed).
     * This aligns with the general guidance that if you need multiple concurrent connections
     * you create your own connection factories and wire them into listener containers.
     */
    @Override
    public void configureRabbitListeners(RabbitListenerEndpointRegistrar registrar) {
        registrar.setEndpointRegistry(this.rabbitListenerEndpointRegistry);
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
                .join();

    }

    public void loadTenant(TenantConfig config) throws ParseException {
        CompletableFuture.allOf(
                CompletableFuture.runAsync(() -> this.registerListeners(config))
        ).join();
        markServingForTenant(config);
    }

    private void registerListeners(TenantConfig config){
        // register 2 common listeners for all tenants, each bound to a different broker container factory
        //create queue name from TenantConfig
        String genericSystemQueue = "from.sys.to."+config.getNamespaceName()+".queue";

        //create generic queue listener

        MessageListener<String> genericListener =
                new GenericQueueMessageListener<>();

        registerListener(config.getNamespaceName(), "listener-"+genericSystemQueue,
                genericSystemQueue, genericListener);

        //create common tenant specific queue listener
        MessageListener<String> tenantAwareListener =
                new GenericQueueMessageListener<>();
        String commonTenantSpecificQueue = config.getNamespaceName()+"."+
                config.getTenantId()+"."+
                config.getEnv()+"."+
                "event.queue";
        registerListener(config.getNamespaceName(),
                "listener-"+commonTenantSpecificQueue,
                commonTenantSpecificQueue, tenantAwareListener);
    }

    private void registerListener(String brokerName,
                                  String endpointId,
                                  String queueName,
                                  MessageListener handler) {

        SimpleRabbitListenerEndpoint endpoint = new SimpleRabbitListenerEndpoint();
        endpoint.setId(endpointId);
        endpoint.setQueues(new Queue(queueName));
        //endpoint.setQueueNames(queueName);
        endpoint.setMessageListener(handler);

        registry.registerListenerContainer(endpoint, containerFactory(brokerName));

    }


    @EventListener(ContextRefreshedEvent.class)
    public void verify() {
        logger.info("LISTENER IDS: " + registry.getListenerContainerIds());
        // If this is empty, your 'configureRabbitListeners' method was never executed.
    }

    public void markServingForTenant(TenantConfig config) {
        String exchange = "from.sys.to."+config.getNamespaceName()+".topic";

        JsonRpcRabbitMessage<String> rpcMessage =
                new JsonRpcRabbitMessage<>(
                        "order.created",
                        "Posted message for generic topic for tenant: "+ config.getTenantId(),
                        "abc-123"
                );

        rabbitTemplate(config.getTenantId()).convertAndSend(
                exchange,
                config.getNamespaceName(),
                rpcMessage,
                message -> {
                    message.getMessageProperties()
                            .setCorrelationId(MDC.get("correlationId"));

                    // AMQP headers (like HTTP headers)
                    message.getMessageProperties()
                            .setHeader("tenant", config.getTenantId());

                    message.getMessageProperties()
                            .setHeader("source", "metadata-service");

                    message.getMessageProperties()
                            .setContentType("application/json");

                    return message;
                }
        );

    }
}
