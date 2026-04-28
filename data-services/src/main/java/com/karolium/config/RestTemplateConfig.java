package com.karolium.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import com.karolium.config.tenant.context.TenantContext;

@Configuration
public class RestTemplateConfig {


    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getInterceptors().add((request, body, execution) -> {
            request.getHeaders().set("X-Tenant-ID", TenantContext.getTenantId());
            request.getHeaders().set("X-Username", TenantContext.getUsername());
            request.getHeaders().set("X-Env", TenantContext.getEnv());

            return execution.execute(request, body);
        });
        return restTemplate;
    }
}
