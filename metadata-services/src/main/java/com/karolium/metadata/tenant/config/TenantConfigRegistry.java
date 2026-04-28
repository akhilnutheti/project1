package com.karolium.metadata.tenant.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;



@Component
public class TenantConfigRegistry {

    private final Map<String, TenantConfig> tenantConfigs = new ConcurrentHashMap<>();
    private final AtomicBoolean fullyLoaded = new AtomicBoolean(false);

    @Autowired
    TenantConfigProperties tenantConfigProperties;

    public Mono<Void> loadAllTenants() {
        return fetchTenantConfigs()
                .doOnNext(tc -> tenantConfigs.put(tc.getTenantId(), tc))

                .then(Mono.fromRunnable(() -> fullyLoaded.set(true)));
    }

    private Flux<TenantConfig> fetchTenantConfigs() {
        return Flux.fromIterable(tenantConfigProperties.getTenantConfigs())
                .delayElements(Duration.ofMillis(200));
    }

    public boolean isFullyLoaded() {
        return fullyLoaded.get();
    }

    public int loadedCount() {
        return tenantConfigs.size();
    }
}