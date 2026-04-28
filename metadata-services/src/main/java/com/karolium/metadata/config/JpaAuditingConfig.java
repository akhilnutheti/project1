package com.karolium.metadata.config;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.karolium.metadata.tenant.context.TenantContext;

/**
 * Enables JPA auditing with our custom {@link AuditorAware}.
 * The auditorAwareRef must match the bean name of AuditAwareImpl.
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JpaAuditingConfig {

    /**
     * Provides the "current user" string written into {@code created_by_user_name}
     * and {@code modified_by_user_name}.
     */
    @Bean
    public AuditorAware<String> auditorAware() {
        return () -> {
            String username = TenantContext.getUsername();
            return (username != null && !username.isBlank())
                ? Optional.of(username)
                : Optional.of("system");
        };
    }
}
