package com.karolium.config.tenant.datasource;

import org.springframework.stereotype.Component;

import com.karolium.config.tenant.config.TenantConfig;
import com.karolium.config.tenant.secrets.config.TenantSecrets;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Component
public class TenantDataSourceFactory {


    public HikariDataSource createPool(
            TenantConfig cfg,
            TenantSecrets secrets) {

        HikariConfig hc = new HikariConfig();
        hc.setJdbcUrl(secrets.getDbUri());
        hc.setUsername(secrets.getDbDDLUser());
        hc.setPassword(secrets.getDbDDLPassword());
        hc.setSchema(secrets.getDbSchemaName());
        hc.setPoolName("TenantPool-" + cfg.getTenantId());
        hc.setMaximumPoolSize(cfg.getPoolSize());
        hc.setIdleTimeout(cfg.getIdleTimeout());
        hc.setMaxLifetime(cfg.getMaxLife());

        if (secrets.isDbSSLEnabled()) {
            hc.addDataSourceProperty("ssl", "true");
            hc.addDataSourceProperty("sslmode", "verify-full");
            hc.addDataSourceProperty("sslrootcert", "/certs/global-bundle.pem");
        }

        hc.setConnectionInitSql(
                "SET search_path TO \"" + secrets.getDbSchemaName() + "\", public");

        return new HikariDataSource(hc);
    }

}
