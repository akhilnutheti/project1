package com.karolium.config.tenant.persistence;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.stereotype.Component;

import com.karolium.clients.common.MetaDataService;
import com.karolium.dto.MetadataSummaryResponse;
import com.karolium.repository.entity.DynamicEntityChangeLogRepository;
import com.karolium.util.enums.MetadataType;
import com.karolium.util.logging.CustomLogger;

import jakarta.persistence.EntityManagerFactory;

/**
 * Registry of per-tenant EntityManagerFactory instances.
 * Each tenant gets its own EMF scoped to its PostgreSQL schema.
 *
 * hbm.xml source — PostgreSQL, not the filesystem:
 *   On every registerEMF() call, all ACTIVE dynamic entity hbm.xml documents
 *   are loaded from entity_changelogs.hbm_xml (latest version per entity)
 *   and passed to Hibernate via hibernate.mapping_files (requires temp files
 *   because LocalContainerEntityManagerFactoryBean does not expose addInputStream).
 *   Temp files are written to java.io.tmpdir and deleted immediately after
 *   fb.afterPropertiesSet() completes — never accumulate.
 *
 * Thread safety:
 *   ConcurrentHashMap for lock-free reads.
 *   Synchronized writes with build-then-swap pattern to eliminate the
 *   unavailability window that exists when evict precedes build.
 *
 * @author Sateesh patil
 */
@Component
public class TenantEMFRegistry {

    private final Map<String, EntityManagerFactory> tenantEMFs = new ConcurrentHashMap<>();
    private final CustomLogger logger = new CustomLogger(TenantEMFRegistry.class);

    @Lazy
    @Autowired(required = false)
    private DynamicEntityChangeLogRepository changeLogRepository;

    @Autowired
    private MetaDataService metaDataService;

    // ─── Public API ───────────────────────────────────────────────────────────

    /**
     * Builds a new EMF for the given schema and swaps it atomically.
     * The old EMF is closed AFTER the new one is in place — eliminating
     * the unavailability window.
     */
    public synchronized void registerEMF(String schemaName, DataSource dataSource, String tenantId) {

        logger.info("Building EntityManagerFactory for schema: {}", schemaName);

        List<File> tempFiles = new ArrayList<>();

        LocalContainerEntityManagerFactoryBean fb =
            new LocalContainerEntityManagerFactoryBean();
        fb.setDataSource(dataSource);
        fb.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        fb.setPersistenceUnitName("tenant-" + schemaName);
        fb.setPackagesToScan("com.ucbos");

        Map<String, Object> props = buildJpaProperties(schemaName);

        List<String> hbmPaths = loadMappingPathsFromDb(schemaName, tempFiles, tenantId);
        if (!hbmPaths.isEmpty()) {
            props.put("hibernate.mapping_files", String.join(",", hbmPaths));
            logger.info("Loaded {} dynamic entity mapping(s) for schema: {}",
                hbmPaths.size(), schemaName);
        }

        fb.setJpaPropertyMap(props);

        try {
            fb.afterPropertiesSet();
        } finally {
            // Always clean up temp files — even if EMF build fails
            deleteTempFiles(tempFiles, schemaName);
        }

        EntityManagerFactory newEmf = fb.getObject();

        // ── Build-then-swap: new EMF is live before old one is closed ──────────
        // Concurrent reads via getEMF() see either old or new — never null.
        EntityManagerFactory oldEmf = tenantEMFs.put(schemaName, newEmf);

        if (oldEmf != null && oldEmf.isOpen()) {
            oldEmf.close();
            logger.info("Old EMF closed for schema: {}", schemaName);
        }

        logger.info("EntityManagerFactory registered for schema: {}", schemaName);
    }

    public synchronized void evictEMF(String schemaName) {

        EntityManagerFactory emf = tenantEMFs.remove(schemaName);
        if (emf != null && emf.isOpen()) {
            emf.close();
            logger.info("EMF evicted for schema: {}", schemaName);
        } else {
            logger.warn("No open EMF found to evict for schema: {}", schemaName);
        }
    }

    public EntityManagerFactory getEMF(String schemaName) {

        EntityManagerFactory emf = tenantEMFs.get(schemaName);
        if (emf == null) {
            throw new IllegalStateException(
                "No EMF registered for schema: " + schemaName
                    + ". Tenant may still be provisioning.");
        }
        return emf;
    }

    public boolean isEMFRegistered(String schemaName) {
        return tenantEMFs.containsKey(schemaName);
    }

    public int getRegisteredEMFCount() {
        return tenantEMFs.size();
    }

    // ─── Private helpers ──────────────────────────────────────────────────────

    /**
     * Reads the latest hbm_xml for all ACTIVE entities from entity_changelogs.
     * Writes each to a temp file (required by hibernate.mapping_files path resolution).
     * Temp file references are collected in tempFiles for cleanup by the caller.
     */
    private List<String> loadMappingPathsFromDb(String schemaName,
        List<File> tempFiles, String tenantId) {
        List<String> paths = new ArrayList<>();

        if (changeLogRepository == null) {
            logger.debug("Repositories not available — skipping dynamic mapping load "
                + "for schema: {}", schemaName);
            return paths;
        }

        try {
            List<MetadataSummaryResponse> activeEntities =
                metaDataService.getAllByType(MetadataType.ENTITY, tenantId);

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

                    File tmp = File.createTempFile(
                        "hbm-emf-" + schemaName + "-" + entity.name() + "-", ".xml");

                    try (FileWriter fw = new FileWriter(tmp)) {
                        fw.write(hbmXml);
                    }

                    tempFiles.add(tmp);             // caller cleans up after EMF builds
                    paths.add(tmp.getAbsolutePath());

                    logger.debug("Wrote temp hbm.xml for EMF — entity: {}, schema: {}",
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

        return paths;
    }

    /**
     * Deletes all temp hbm files created during EMF build.
     * Called in finally after fb.afterPropertiesSet() so files
     * are always cleaned up regardless of success or failure.
     */
    private void deleteTempFiles(List<File> tempFiles, String schemaName) {

        int deleted = 0;
        for (File f : tempFiles) {
            if (f.exists() && f.delete()) {
                deleted++;
            }
        }
        if (deleted > 0) {
            logger.debug("Cleaned up {} temp hbm file(s) for schema: {}", deleted, schemaName);
        }
    }

    private static Map<String, Object> buildJpaProperties(String schemaName) {

        Map<String, Object> props = new HashMap<>();
        // hibernate.dialect intentionally omitted — auto-detected from PostgreSQL driver
        props.put("hibernate.default_schema",                        schemaName);
        props.put("hibernate.hbm2ddl.auto",                          "none");
        props.put("hibernate.show_sql",                              "false");
        props.put("hibernate.jdbc.batch_size",                       "50");
        props.put("hibernate.order_inserts",                         "true");
        props.put("hibernate.order_updates",                         "true");
        props.put("hibernate.jdbc.batch_versioned_data",             "true");
        props.put("hibernate.connection.provider_disables_autocommit", "true");
        return props;
    }
}