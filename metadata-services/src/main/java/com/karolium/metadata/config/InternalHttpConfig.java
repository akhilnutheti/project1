package com.karolium.metadata.config;


import java.time.Duration;

import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
@Configuration
public class InternalHttpConfig {

    @Bean
    public RestTemplateBuilder restTemplateBuilder() {
        return new RestTemplateBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(30));
    }
}