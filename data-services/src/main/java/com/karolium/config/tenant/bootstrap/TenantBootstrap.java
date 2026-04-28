package com.karolium.config.tenant.bootstrap;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.karolium.config.tenant.config.TenantConfigRegistry;
import com.karolium.util.logging.CustomLogger;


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