package com.karolium.metadata.tenant.datasource;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import com.karolium.metadata.tenant.config.TenantConfig;
import com.karolium.metadata.tenant.secrets.config.TenantSecrets;
import com.karolium.metadata.tenant.persistence.TenantSessionFactoryRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zaxxer.hikari.HikariDataSource;

/**
 * Registry of per-tenant HikariCP connection pools.
 *
 * On registerPool(): creates HikariCP pool and registers SessionFactory
 * for dynamic entity CRUD via TenantSessionFactoryRegistry.
 *
 * On evictPool(): evicts SessionFactory first (releases connections back
 * to the pool), then closes the pool — correct shutdown order.
 *
 * @author Sateesh patil
 */
@Component
public class TenantDataSourceRegistry {

    private final Map<String, HikariDataSource> pools = new ConcurrentHashMap<>();

    @Autowired
    private TenantDataSourceFactory poolFactory;


    @Autowired
    private TenantSessionFactoryRegistry sessionFactoryRegistry;

    public synchronized void register(
            TenantConfig cfg, TenantSecrets secrets) {

        if (pools.containsKey(cfg.getTenantId())) return;

        HikariDataSource ds =
                poolFactory.createPool(cfg, secrets);

        pools.put(cfg.getTenantId(), ds);
        sessionFactoryRegistry.registerSessionFactory(
                cfg.getTenantId(), secrets.getDbSchemaName(), ds);

    }


    public synchronized void evict(String tenantId) {
        sessionFactoryRegistry.evictSessionFactory(tenantId);
        DataSource ds = pools.remove(tenantId);
        if (ds instanceof AutoCloseable closeable) {
            try { closeable.close(); } catch (Exception ignored) {}
        }
    }


    public Map<Object, Object> snapshot() {
        return new HashMap<>(pools);
    }

    public DataSource get(String tenantId) {
        return pools.get(tenantId);
    }

    public boolean isPoolRegistered(String trimmedTenantId) {
        return get(trimmedTenantId) != null;
    }
}