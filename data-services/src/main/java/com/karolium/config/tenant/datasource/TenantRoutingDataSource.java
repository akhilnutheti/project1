package com.karolium.config.tenant.datasource;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.springframework.stereotype.Component;

import com.karolium.config.tenant.context.TenantContext;

import jakarta.annotation.PostConstruct;

/**
 * Routes DB connections to the correct tenant's HikariCP pool based on the schemaName stored in TenantContext.
 * Registered as the primary DataSource bean in DataSourceConfig. TenantPoolRegistry.refreshRoutingDataSource() updates
 * the target map whenever a pool is added or removed.
 *
 * @author Sateesh patil
 */
@Component
public class TenantRoutingDataSource extends AbstractRoutingDataSource {

    private final TenantDataSourceRegistry poolRegistry;

    public TenantRoutingDataSource(TenantDataSourceRegistry poolRegistry) {
        this.poolRegistry = poolRegistry;
    }

    @Override
    protected Object determineCurrentLookupKey()  {
        return TenantContext.getTenantId();
    }

    @PostConstruct
    public void init() {

        super.setTargetDataSources(poolRegistry.snapshot());
        super.afterPropertiesSet();
    }

    public synchronized void refresh() {
        super.setTargetDataSources(poolRegistry.snapshot());
        super.afterPropertiesSet();
    }
}
