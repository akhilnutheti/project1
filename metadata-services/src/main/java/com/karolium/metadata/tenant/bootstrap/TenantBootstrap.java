package com.karolium.metadata.tenant.bootstrap;

import com.karolium.metadata.logging.CustomLogger;
import com.karolium.metadata.tenant.config.TenantConfigRegistry;
import com.karolium.metadata.tenant.persistence.TenantEMFRegistry;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class TenantBootstrap implements ApplicationRunner {
    private final CustomLogger logger = new CustomLogger(TenantBootstrap.class);

    private final TenantConfigRegistry registry;

    public TenantBootstrap(TenantConfigRegistry registry) {
        this.registry = registry;
    }

    @Override
    public void run(ApplicationArguments args) {
        registry.loadAllTenants()
                .subscribe(
                        null,
                        ex -> logger.error("Tenant loading failed", ex),
                        () -> logger.info("All tenant configs loaded")
                );
    }
}