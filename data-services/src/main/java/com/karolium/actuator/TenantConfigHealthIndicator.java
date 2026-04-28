package com.karolium.actuator;





import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.ReactiveHealthIndicator;
import org.springframework.boot.health.contributor.Status;
import org.springframework.stereotype.Component;

import com.karolium.config.tenant.config.TenantConfigRegistry;

import reactor.core.publisher.Mono;

@Component
public class TenantConfigHealthIndicator implements ReactiveHealthIndicator {

    private final TenantConfigRegistry registry;

    public TenantConfigHealthIndicator(TenantConfigRegistry registry) {
        this.registry = registry;
    }

    @Override
    public Mono<Health> health() {
        return Mono.fromSupplier(() -> {
            if (registry.isFullyLoaded()) {
                return Health.up()
                        .withDetail("tenantsLoaded", registry.loadedCount())
                        .withDetail("status", "All tenant configs loaded")
                        .build();
            }

            return Health.status(Status.OUT_OF_SERVICE)
                    .withDetail("tenantsLoaded", registry.loadedCount())
                    .withDetail("reason", "Tenant configs still loading")
                    .build();
        });
    }
}