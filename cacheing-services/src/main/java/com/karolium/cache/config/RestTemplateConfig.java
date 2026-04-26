package com.karolium.cache.config;


import com.karolium.cache.tenant.context.TenantContext;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getInterceptors().add((request, body, execution) -> {
            request.getHeaders().set("X-Tenant-Id", TenantContext.getTenantId());
            request.getHeaders().set("userName", TenantContext.getUsername());
            return execution.execute(request, body);
        });
        return restTemplate;
    }
}
