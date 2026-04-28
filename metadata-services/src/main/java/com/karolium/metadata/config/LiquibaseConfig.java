package com.karolium.metadata.config;

import java.io.File;
import java.sql.Connection;

import org.springframework.context.annotation.Configuration;

import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import liquibase.resource.FileSystemResourceAccessor;
import lombok.extern.slf4j.Slf4j;

/**
 * Programmatic Liquibase runner — two modes:
 * 1. runMigrations(connection, schemaName, changelogPath)
 *    changelogPath is a classpath resource (e.g. "db/ucbos/changelog-master.xml")
 *    Used by UcbosBootstrapService and TenantProvisioningService.
 * 2. runMigrations(connection, schemaName, changelogPath) where changelogPath
 *    is an absolute file path (temp file from EntityDefinitionService).
 *    Detected automatically — if path starts with "/" or contains ":\\" it's a file path.
 * Idempotent — only applies changesets not yet in databaseChangelog.
 * @author Sateesh patil
 */
@Configuration
@Slf4j
public class LiquibaseConfig {

    /**
     * Runs Liquibase migrations. Detects classpath vs filesystem path automatically.
     *
     * @param connection    JDBC connection (caller is responsible for closing)
     * @param schemaName    Target PostgreSQL schema
     * @param changelogPath Classpath path OR absolute file path to changelog XML
     */
    public void runMigrations(Connection connection, String schemaName, String changelogPath) {
        log.info("Running Liquibase: schema={}, changelog={}", schemaName, changelogPath);
        try {
            connection.createStatement().execute("SET search_path TO \"" + schemaName + "\", public");

            Database database = DatabaseFactory.getInstance()
                .findCorrectDatabaseImplementation(new JdbcConnection(connection));

            database.setDefaultSchemaName(schemaName);
            database.setLiquibaseSchemaName(schemaName);

            Liquibase liquibase = getLiquibase(changelogPath, database);

            liquibase.update(new Contexts(), new LabelExpression());
            log.info("Liquibase completed: schema={}", schemaName);

        } catch (Exception ex) {
            log.error("Liquibase failed: schema={}, changelog={}, error={}",
                schemaName, changelogPath, ex.getMessage(), ex);
            throw new RuntimeException(
                "Liquibase migration failed for schema [" + schemaName + "]: " + ex.getMessage(), ex);
        }
    }

    private static Liquibase getLiquibase(String changelogPath, Database database) {

        Liquibase liquibase;

        // Detect if this is an absolute file path (temp file) or classpath resource
        boolean isFilePath = changelogPath.startsWith("/")
            || (changelogPath.length() > 2 && changelogPath.charAt(1) == ':')
            || changelogPath.startsWith("\\\\");

        if (isFilePath) {

            // Filesystem mode — used by EntityDefinitionService for dynamic changesets
            File changelogFile = new File(changelogPath);
            liquibase = new Liquibase(changelogFile.getName(),
                new FileSystemResourceAccessor(changelogFile.getParentFile()), database);

        } else {

            // Classpath mode — used for ucbos + tenant schema migrations
            liquibase = new Liquibase(changelogPath, new ClassLoaderResourceAccessor(), database);

        }

        return liquibase;
    }
}
