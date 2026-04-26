package com.karolium.cache.config;

/**
 * Configures the RestTemplateBuilder used by EntityDefinitionClient
 * for internal HTTP calls between services within the same JVM.
 *
 * Timeouts are intentionally generous — internal calls hit localhost
 * and should be fast, but EntityDefinitionService runs Liquibase DDL
 * which can take a few seconds on first run.
 *
 * @author Sateesh patil
 */
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Configuration
public class InternalHttpConfig {

    @Bean
    RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}