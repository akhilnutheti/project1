package com.karolium.config.tenant.config;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
@ConfigurationProperties
public class TenantConfigProperties {

    @Value("${karolium.configs.tenants}")
    String tenantConfigs;

    /* ============================================================
       Tenant Loading
       ============================================================ */
    @Bean
    public List<TenantConfig> getTenantConfigs()  {
        try {
            return new ObjectMapper().readValue(Base64.getDecoder().decode(tenantConfigs),
                    new TypeReference<List<TenantConfig>>() {});
        } catch (IOException e) {
            throw new Error("No Tenants Configured!",e);
        }
    }

    public TenantConfig getBootstrapTenantConfig() {
        return getTenantConfigs().iterator().next();
    }
}
