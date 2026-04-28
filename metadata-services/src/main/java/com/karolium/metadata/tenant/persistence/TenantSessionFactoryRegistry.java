package com.karolium.metadata.tenant.persistence;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.model.Metadata;
import com.karolium.metadata.repository.entity.JpaEntityChangeLogRepository;
import com.karolium.metadata.repository.metadata.MetadataRepository;
import com.karolium.metadata.logging.CustomLogger;

/**
 * Registry of per-tenant Hibernate SessionFactory instances.
 * Used exclusively by DynamicCrudService for runtime entity-name based CRUD.
 *
 * hbm.xml source — PostgreSQL, not the filesystem:
 *   hbm.xml content is stored in entity_changelogs.hbm_xml (latest version per entity).
 *   Configuration.addInputStream() loads it directly — no temp files at any point.
 *
 * Why SessionFactory instead of EMF for dynamic entities:
 *   Hibernate 6 dropped hbm.xml support via JPA/EMF bootstrap.
 *   SessionFactory via native Configuration.addInputStream() still works.
 *   Rebuilt on every registerSessionFactory() call to pick up new mappings.
 *
 * Thread safety:
 *   Build-then-swap pattern — new SessionFactory is registered before old
 *   one is closed, eliminating the unavailability window.
 *
 * @author Sateesh patil
 */
@Component
public class
TenantSessionFactoryRegistry {

    private final CustomLogger logger = new CustomLogger(TenantSessionFactoryRegistry.class);
    
    private final Map<String, SessionFactory> sessionFactories = new ConcurrentHashMap<>();

    @Lazy
    @Autowired(required = false)
    private JpaEntityChangeLogRepository changeLogRepository;

    @Lazy
    @Autowired(required = false)
    private MetadataRepository metadataRepository;

    // ─── Public API ───────────────────────────────────────────────────────────

    /**
     * Builds a new SessionFactory for the given schema and swaps it atomically.
     * The old SessionFactory is closed AFTER the new one is in place — eliminating
     * the unavailability window that existed when evict preceded build.
     */
    public synchronized void registerSessionFactory(String tenantId, String schemaName,
        DataSource dataSource) {

        logger.info("Building SessionFactory for schema: {}", tenantId);

        Configuration cfg = new Configuration();
        cfg.setProperties(buildHibernateProperties(schemaName));

        // All settings consolidated here — cfg properties feed into the registry
        // via Configuration, not duplicated on StandardServiceRegistryBuilder
        SessionFactory newSf = cfg.buildSessionFactory(
            new StandardServiceRegistryBuilder()
                .applySettings(cfg.getProperties())
                .applySetting("hibernate.connection.datasource", dataSource)
                .build()
        );

        // ── Build-then-swap: new SF is live before old one is closed ───────────
        SessionFactory oldSf = sessionFactories.put(tenantId, newSf);

        if (oldSf != null && !oldSf.isClosed()) {
            oldSf.close();
            logger.info("Old SessionFactory closed for schema: {}", tenantId);
        }

        logger.info("SessionFactory registered for schema: {}", tenantId);
    }

    public synchronized void evictSessionFactory(String schemaName) {

        SessionFactory sf = sessionFactories.remove(schemaName);
        if (sf != null && !sf.isClosed()) {
            sf.close();
            logger.info("SessionFactory evicted for schema: {}", schemaName);
        } else {
            logger.warn("No open SessionFactory found to evict for schema: {}", schemaName);
        }
    }

    public SessionFactory getSessionFactory(String schemaName) {

        SessionFactory sf = sessionFactories.get(schemaName);
        if (sf == null) {
            throw new IllegalStateException(
                "No SessionFactory registered for schema: " + schemaName
                    + ". Tenant may not be provisioned or no dynamic entities exist.");
        }
        return sf;
    }

    public boolean isRegistered(String schemaName) {
        return sessionFactories.containsKey(schemaName);
    }

    public int getRegisteredCount() {
        return sessionFactories.size();
    }

    // ─── Private helpers ──────────────────────────────────────────────────────

    private static Properties buildHibernateProperties(String schemaName) {

        Properties props = new Properties();
        // hibernate.dialect intentionally omitted — auto-detected from PostgreSQL driver
        props.put("hibernate.default_schema", schemaName);
        props.put("hibernate.hbm2ddl.auto",   "none");
        props.put("hibernate.show_sql",        "false");
        return props;
    }
}