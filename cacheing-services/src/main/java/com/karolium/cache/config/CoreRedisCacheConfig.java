package com.karolium.cache.config;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import com.karolium.cache.constants.*;
import com.karolium.cache.tenant.bootstrap.TenantConfigLoader;
import com.karolium.cache.tenant.config.TenantConfig;
import com.karolium.cache.config.factory.RedisRoutingConnectionFactory;
import com.karolium.cache.logging.CustomLogger;
import io.lettuce.core.RedisURI;
import io.lettuce.core.SslVerifyMode;

import jakarta.annotation.PostConstruct;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.*;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import com.karolium.cache.tenant.secrets.VaultService;
import com.karolium.cache.tenant.secrets.config.TenantSecrets;
import com.karolium.cache.tenant.config.TenantConfig;
import com.karolium.cache.tenant.config.TenantConfigProperties;
import org.springframework.retry.RetryCallback;
import org.springframework.retry.RetryContext;
import org.springframework.retry.RetryListener;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.support.RetryTemplate;  

/**
 * Class for Redis cache connection factory supporting both
 * standalone and cluster modes (AWS Cache, Azure Redis, local Redis).
 *
 * @author Sudha Niralagi
 */
@EnableCaching
@Configuration
public class CoreRedisCacheConfig {

    private final CustomLogger logger = new CustomLogger(CoreRedisCacheConfig.class);

    @Autowired
    private VaultService vaultService;

    @Autowired
    TenantConfigProperties tenantConfigs;

    //@Autowired
    //TenantConfigLoader tenantConfigLoader;

    /**
     * tenantId.env -> ConnectionFactory
     */
    private final ConcurrentMap<Object, RedisConnectionFactory> factories =
            new ConcurrentHashMap<Object, RedisConnectionFactory>();


    @Bean
    public RedisConnectionFactory routingRedisConnectionFactory(TenantConfigLoader loader) {
        // 1. Manually create target factories
        // 2. Call YOUR custom constructor
        //tenantConfigLoader.loadAllTenants();
        return new RedisRoutingConnectionFactory(loader.getFactory());
    }

    public RedisConnectionFactory createFactory(TenantConfig cfg, TenantSecrets secretConfig) {
        //to be done as stream... for each Tenant
        LettuceConnectionFactory factory = null;
        logger.debug("Setting up Redis connection factory");
        
        if (true) {//TODO isClusterEnabled()

            // This method parses the URI and returns the appropriate configuration (Standalone, Sentinel, or Cluster)
            RedisURI redisUri = RedisURI.builder()
                    .redis(secretConfig.getHost(), secretConfig.getPort())
                    .withSsl(true)
                    .withDatabase(0)
                    .withVerifyPeer(false) // TODO Disable peer verification only for "Local"
                    .build();
            // 2. Create the Configuration
            RedisClusterConfiguration clusterConfig = new RedisClusterConfiguration();

            // 3. Add node from URI
            clusterConfig.addClusterNode(new RedisNode(redisUri.getHost(), redisUri.getPort()));

            // 4. Set Password
            if (secretConfig.getPassword() != null) {
                clusterConfig.setPassword(RedisPassword.of(secretConfig.getPassword()));
            }

            // 2. Client Configuration for SSL
            LettuceClientConfiguration clientConfig = LettuceClientConfiguration.builder()
                    .commandTimeout(Duration.ofSeconds(20)) //TODO load from properties
                    .useSsl() // Sets SSL to true
                    .verifyPeer(SslVerifyMode.NONE)//TODO only for local
                    .build();

            // 3. Create Connection Factory
            factory = new LettuceConnectionFactory(clusterConfig, clientConfig);
            // You can then use this to create your factory
            factory.afterPropertiesSet();

        }else{
            RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
            config.setHostName(secretConfig.getHost());
            config.setPort(secretConfig.getPort());
            config.setUsername(secretConfig.getUsername());
            config.setPassword(RedisPassword.of(secretConfig.getPassword()));
            factory =  new LettuceConnectionFactory(config);
        }
        return factory;
    }

    
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisRoutingConnectionFactory factory) {
        if (factory == null){
            return null;
        }

        RedisTemplate<String, Object> template = new RedisTemplate<>();

        RetryTemplate retryTemplate = new RetryTemplate();
        // 1. Define backoff (don't hammer the server)
        ExponentialBackOffPolicy backOffPolicy = new ExponentialBackOffPolicy();
        backOffPolicy.setInitialInterval(500);
        retryTemplate.setBackOffPolicy(backOffPolicy);

        // 2. Add a Listener to reset factory on failure
        retryTemplate.registerListener(new RetryListener() {
            @Override
            public <T, E extends Throwable> void onError(RetryContext context, RetryCallback<T, E> callback, Throwable throwable) {
                if (throwable instanceof Exception) {
                    logger.warn("Auth failure detected, resetting connection factory...");
                    factory.refresh();
                }
            }
        });
        template.setConnectionFactory(factory);
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return template;
    }

    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory connectionFactory) {

        RedisCacheConfiguration cacheConfig = RedisCacheConfiguration.defaultCacheConfig()
                //.entryTtl(Duration.ofSeconds(ucbosUtilHelper.getExpirationTime()))
                .disableKeyPrefix()
                .disableCachingNullValues()
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(
                        new GenericJackson2JsonRedisSerializer()));

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(cacheConfig)
                .build();
    }

   
}
