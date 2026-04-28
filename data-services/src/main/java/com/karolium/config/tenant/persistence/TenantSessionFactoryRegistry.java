package com.karolium.config.tenant.persistence;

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
import org.springframework.stereotype.Component;

import com.karolium.clients.common.MetaDataService;
import com.karolium.dto.MetadataSummaryResponse;
import com.karolium.repository.entity.DynamicEntityChangeLogRepository;
import com.karolium.util.enums.MetadataType;
import com.karolium.util.logging.CustomLogger;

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
    private DynamicEntityChangeLogRepository changeLogRepository;

    @Autowired
    private MetaDataService metadataService;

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

        int mappingCount = loadMappingsFromDb(cfg, schemaName, tenantId);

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

        logger.info("SessionFactory registered for schema: {} ({} dynamic mapping(s))",
            tenantId, mappingCount);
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

    /**
     * Loads latest hbm_xml for all ACTIVE entities from entity_changelogs
     * directly into Hibernate Configuration via addInputStream.
     * No temp files written to disk.
     */
    private int loadMappingsFromDb(Configuration cfg, String schemaName, String tenantId) {

        if (changeLogRepository == null) {
            logger.debug("Repositories not available — SessionFactory built without "
                + "dynamic mappings for schema: {}", schemaName);
            return 0;
        }

        int count = 0;

        try {
            List<MetadataSummaryResponse> activeEntities =
                metadataService.getAllByType(MetadataType.ENTITY, tenantId);

            for (MetadataSummaryResponse entity : activeEntities) {
                try {
                    String hbmXml = changeLogRepository
                        .findLatestHbmXmlByMetadataId(entity.id())
                        .orElse(null);

                    if (hbmXml == null) {
                        logger.warn("No hbm_xml found for entity: {}, schema: {} — skipping",
                            entity.name(), schemaName);
                        continue;
                    }

                    cfg.addInputStream(new ByteArrayInputStream(
                        hbmXml.getBytes(StandardCharsets.UTF_8)));
                    count++;

                    logger.debug("Loaded hbm.xml — entity: {}, schema: {}",
                        entity.name(), schemaName);

                } catch (Exception e) {
                    logger.warn("Failed to load hbm for entity: {}, schema: {} — {}",
                        entity.name(), schemaName, e.getMessage());
                }
            }

        } catch (Exception e) {
            logger.warn("Could not query active entities for schema: {} — {}",
                schemaName, e.getMessage());
        }

        return count;
    }

    private static Properties buildHibernateProperties(String schemaName) {

        Properties props = new Properties();
        // hibernate.dialect intentionally omitted — auto-detected from PostgreSQL driver
        props.put("hibernate.default_schema", schemaName);
        props.put("hibernate.hbm2ddl.auto",   "none");
        props.put("hibernate.show_sql",        "false");
        return props;
    }
}