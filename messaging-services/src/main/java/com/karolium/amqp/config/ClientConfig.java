package com.karolium.amqp.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.karolium.amqp.config.factory.RabbitRoutingConnectionFactory;
import com.karolium.amqp.constants.BaseConstants;

import com.karolium.amqp.tenant.config.TenantConfig;
import com.karolium.amqp.tenant.config.TenantConfigProperties;
import com.karolium.amqp.tenant.secrets.VaultService;
import com.karolium.amqp.tenant.secrets.config.TenantSecrets;
import com.karolium.amqp.tenant.secrets.impl.TenantSecretsService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.simple.parser.ParseException;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

@Configuration
@ConfigurationProperties(prefix = "bean")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ClientConfig {

    private String message = "Message from backend is: %s <br/> Services : %s";

    @Autowired
    TenantConfigProperties tenantConfigProperties;
    @Autowired
    TenantSecretsService tenantSecretsService;

    @Bean
    public ObjectMapper objectMapper() {
        return JsonMapper.builder()
                .findAndAddModules()
                .build();
    }

}