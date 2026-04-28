package com.karolium.services.impl;


import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.karolium.config.LiquibaseConfig;

import com.karolium.config.tenant.context.TenantContext;
import com.karolium.config.tenant.datasource.TenantDataSourceRegistry;
import com.karolium.config.tenant.persistence.TenantEMFRegistry;
import com.karolium.config.tenant.persistence.TenantSessionFactoryRegistry;
import com.karolium.dto.EntityArtifacts;
import com.karolium.dto.EntitySchemaRequest;
import com.karolium.exceptions.LiquibaseApplyException;
import com.karolium.services.ArtifactGenerationService;
import com.karolium.services.EntitySchemaService;
import com.karolium.util.logging.CustomLogger;
import com.karolium.util.models.entity.DynamicEntityChangeLog;
import com.karolium.repository.entity.DynamicEntityChangeLogRepository;
import com.zaxxer.hikari.HikariDataSource;

import lombok.RequiredArgsConstructor;

/**
 * Orchestrates all schema change operations:
 *  1. Generate hbm.xml + Liquibase script from the inbound JpaEntityMetadata
 *  2. Apply the Liquibase changeset (DDL)
 *  3. Persist DynamicEntityChangeLog (audit + hbm source of truth)
 *  4. Reload EMF + SessionFactory after transaction commits
 */
@Service
@RequiredArgsConstructor
public class EntitySchemaServiceImpl implements EntitySchemaService {

    private final CustomLogger logger = new CustomLogger(EntitySchemaServiceImpl.class);

    private final DynamicEntityChangeLogRepository  changeLogRepository;
    private final TenantSessionFactoryRegistry      sessionFactoryRegistry;
    private final TenantDataSourceRegistry          poolRegistry;
    private final TenantEMFRegistry                 tenantEMFRegistry;
    private final LiquibaseConfig                   liquibaseConfig;
    private final ArtifactGenerationService         artifactGenerationService;


    @Override
    @Transactional
    public void loadEntity(EntitySchemaRequest request) {

        String tenantId = TenantContext.getTenantId();

        logger.info("Loading entity schema — entity: {}, changeType: {}, version: {}, tenant: {}",
            request.getEntityName(), request.getChangeType(), request.getVersion(), tenantId);

        // ── 1. Generate artifacts (hbm.xml + Liquibase script) ────────────────
        EntityArtifacts artifacts = artifactGenerationService.generate(request);

        // ── 2. Apply DDL ───────────────────────────────────────────────────────
        applyChangeset(artifacts.getLiquibaseScript(), tenantId,
            buildChangesetId(request.getEntityName(), request.getChangeType(),
                request.getVersion()));

        logger.info("Liquibase changeset applied — entity: {}, tenant: {}",
            request.getEntityName(), tenantId);

        // ── 3. Persist changelog ───────────────────────────────────────────────
        saveChangeLog(artifacts);

        // ── 4. Reload runtimes after commit ───────────────────────────────────
        scheduleRuntimeReload(tenantId, request.getEntityName());
    }

    @Override
    public void reloadSessionFactory(String tenantId) {
        logger.info("Manual SessionFactory reload requested — tenantId: {}", tenantId);
        DataSource ds = poolRegistry.get(tenantId);
        String schemaName = ((HikariDataSource) ds).getSchema();
        tenantEMFRegistry.registerEMF(schemaName, ds, null);
        sessionFactoryRegistry.registerSessionFactory(tenantId, schemaName, ds);
        logger.info("SessionFactory reload complete — tenantId: {}", tenantId);
    }

    // ── Private helpers ────────────────────────────────────────────────────────

    private String buildChangesetId(String entityName, String changeType, int version) {
        return changeType.equalsIgnoreCase("DROP_TABLE")
            ? entityName + "_DROP_V" + version
            : entityName + "_V"      + version;
    }

    private void applyChangeset(String changesetXml, String tenantId, String changesetId) {

        logger.info("Applying changeset: {} on schema: {}", changesetId, tenantId);
        File tempFile = null;

        try {
            tempFile = File.createTempFile("dynamic-changeset-", ".xml");

            try (FileWriter writer = new FileWriter(tempFile)) {
                writer.write(changesetXml);
            }

            DataSource tenantDs = poolRegistry.get(tenantId);
            try (Connection conn = tenantDs.getConnection()) {
                liquibaseConfig.runMigrations(conn, ((HikariDataSource) tenantDs).getSchema(), tempFile.getAbsolutePath());
            }

            logger.info("Changeset applied successfully: {}", changesetId);

        } catch (Exception ex) {
            throw new LiquibaseApplyException("Failed to apply dynamic changeset [" + changesetId + "]: "
                + ex.getMessage(), TenantContext.getTenantId(), ex);

        } finally {
            if (tempFile != null && tempFile.exists() && !tempFile.delete()) {
                logger.warn("Failed to delete temp changeset file: {}", tempFile.getAbsolutePath());
            }
        }
    }

    private void saveChangeLog(EntityArtifacts artifacts) {

        DynamicEntityChangeLog changelog = DynamicEntityChangeLog.builder()
            .metadataId(artifacts.getMetadataId())
            .version(artifacts.getVersion())
            .changesetXml(artifacts.getLiquibaseScript())
            .hbmXml(artifacts.getHbmXml())
            .changeType(artifacts.getChangeType())
            .appliedBy(TenantContext.getUsername())
            .build();

        changeLogRepository.save(changelog);

        logger.debug("Changelog saved — metadataId: {}, version: {}, type: {}",
            artifacts.getMetadataId(), artifacts.getVersion(), artifacts.getChangeType());
    }

    private void scheduleRuntimeReload(String tenantId, String entityName) {

        if (!TransactionSynchronizationManager.isSynchronizationActive()) {
            logger.warn("No active transaction — reloading runtimes immediately for tenantId: {}",
                tenantId);
            reloadRuntimes(tenantId, entityName);
            return;
        }

        TransactionSynchronizationManager.registerSynchronization(
            new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    reloadRuntimes(tenantId, entityName);
                }
            }
        );

        logger.debug("Runtime reload scheduled after commit — schema: {}, entity: {}",
            tenantId, entityName);
    }

    /**
     * Reloads EMF + SessionFactory for the given schema.
     * Always called from afterCommit() in normal flow — never inside an active transaction.
     */
    private void reloadRuntimes(String tenantId, String entityName) {

        logger.info("Reloading EMF + SessionFactory — tenant: {}, entity: {}",
            tenantId, entityName);

        try {

            DataSource ds = poolRegistry.get(tenantId);
            String schemaName = ((HikariDataSource) ds).getSchema();
            tenantEMFRegistry.registerEMF(schemaName, ds, null);
            sessionFactoryRegistry.registerSessionFactory(tenantId, schemaName, ds);
            logger.info("EMF + SessionFactory reloaded — schema: {}", schemaName);

        } catch (Exception e) {
            logger.error("Failed to reload runtimes for tenantId: {}", tenantId, e);
            throw new IllegalStateException(
                "DDL applied and changelog saved, but runtime reload failed for tenantId ["
                    + tenantId + "]. Manual reload required via POST /i/generic/schema/reload/"
                    + tenantId, e);
        }
    }

}