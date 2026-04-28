package com.karolium.metadata.config;

import java.util.HashMap;

import javax.sql.DataSource;

import com.karolium.metadata.tenant.config.TenantConfig;
import com.karolium.metadata.tenant.secrets.config.TenantSecrets;
import com.karolium.metadata.tenant.datasource.TenantDataSourceRegistry;
import com.karolium.metadata.tenant.secrets.impl.TenantSecretsService;
import com.karolium.metadata.tenant.config.TenantConfigProperties;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import com.karolium.metadata.tenant.datasource.TenantRoutingDataSource;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.extern.slf4j.Slf4j;

/**
 * Defines two DataSource beans:
 * 1. masterDataSource — fixed to Aurora, search_path=kcp
 *    Password injected from AuroraSecretsConfig (AWS Secrets Manager).
 *    SSL enabled with verify-full + global-bundle.pem.
 * 2. routingDataSource (primary) — TenantRoutingDataSource backed by
 *    per-tenant HikariCP pools. Starts empty; TenantPoolRegistry fills it.
 * @author Sateesh patil
 */
@Configuration
@Slf4j
public class DataSourceConfig {

    @Autowired
    TenantSecretsService tenantSecretsService;

    @Autowired
    TenantDataSourceRegistry tenantDataSourceRegistry;
    @Autowired
    TenantConfigProperties tenantConfigProperties;


    /**
     * masterDataSource — return default Datasource that is required by JPA.
     * SSL configured for Aurora verify-full mode.
     * @return DataSource
     */
    public DataSource masterDataSource(TenantConfig cfg) throws ParseException {
        TenantSecrets tenantSecrets = tenantSecretsService.resolve(cfg);

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(tenantSecrets.getDbUri());
        config.setUsername(tenantSecrets.getDbDDLUser());
        config.setPassword(tenantSecrets.getDbDDLPassword());
        config.setPoolName("TenantPool-kcp_dev");
        config.setSchema(tenantSecrets.getDbSchemaName());
        config.setMaximumPoolSize(cfg.getPoolSize());
        //config.setMinimumIdle(cfg.getMinIdleTime()); TODO later
        //config.setConnectionTimeout(cfg.getConnectionTimeout()); TODO later
        config.setIdleTimeout(cfg.getIdleTimeout());
        config.setMaxLifetime(cfg.getMaxLife());
        config.setMinimumIdle(1);
        config.setConnectionInitSql("SET search_path TO \"" + tenantSecrets.getDbSchemaName() + "\", public");

        // SSL — required for Aurora with sslmode=verify-full
        if (tenantSecrets.isDbSSLEnabled()) {

            config.addDataSourceProperty("ssl",         "true");
            config.addDataSourceProperty("sslmode",     "verify-full");
            config.addDataSourceProperty("sslrootcert", "/certs/global-bundle.pem");
        }

        return new HikariDataSource(config);
    }

    @Bean(name = "routingDataSource")
    @Primary
    public TenantRoutingDataSource routingDataSource() throws ParseException {
        TenantRoutingDataSource routing = new TenantRoutingDataSource(tenantDataSourceRegistry);
        routing.setTargetDataSources(new HashMap<>());
        TenantConfig cfg = tenantConfigProperties.getBootstrapTenantConfig();
        routing.setDefaultTargetDataSource(masterDataSource(cfg));
        routing.afterPropertiesSet();
        log.info("TenantRoutingDataSource initialised (default — pools loaded at startup)");
        return routing;
    }
}
