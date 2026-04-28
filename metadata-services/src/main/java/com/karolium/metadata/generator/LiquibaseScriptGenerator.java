package com.karolium.metadata.generator;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.karolium.metadata.enums.RelationshipType;
import com.karolium.metadata.exception.InvalidEntityMetadataException;
import com.karolium.metadata.model.entity.AttributeMetadata;
import com.karolium.metadata.model.entity.IndexMetadata;
import com.karolium.metadata.model.entity.JpaEntityMetadata;
import com.karolium.metadata.model.entity.RelationshipMetadata;
import com.karolium.metadata.logging.CustomLogger;

/**
 * Generates Liquibase XML changeset scripts for dynamic entity DDL operations.
 *
 * Changeset ID format: {operation}-{table}-{detail}-{uuid-short}
 * UUID suffix guarantees uniqueness across multiple runs
 *
 * @Author Yeshwanth Kumar S
 */
@Component
public class LiquibaseScriptGenerator {

    private final CustomLogger logger = new CustomLogger(LiquibaseScriptGenerator.class);

    /**
     * Generates a CREATE changeset for a brand-new entity.
     */
    public String generateCreateScript(JpaEntityMetadata metadata) {

        validate(metadata);

        StringBuilder sb = new StringBuilder();
        appendHeader(sb);
        appendCreateTable(sb, metadata);
        appendAttachmentsTable(sb, metadata);
        appendIndexChangesets(sb, metadata, metadata.getAttributes(), "create");
        appendRelationshipForeignKeys(sb, metadata, "create");
        appendFooter(sb);

        logger.debug("Generated CREATE script for table: {}", metadata.getTableName());
        return sb.toString();
    }

    /**
     * Generates an ALTER changeset reflecting changes between old and new state.
     */
    public String generateAlterScript(JpaEntityMetadata oldMetadata,
        JpaEntityMetadata newMetadata) {
        validate(newMetadata);

        StringBuilder sb = new StringBuilder();
        appendHeader(sb);
        appendAlterTableColumns(sb, oldMetadata, newMetadata);
        appendAlterAttachmentsTable(sb, oldMetadata, newMetadata);
        appendAlterIndexes(sb, oldMetadata, newMetadata);
        appendAlterRelationshipForeignKeys(sb, oldMetadata, newMetadata);
        appendFooter(sb);

        logger.debug("Generated ALTER script for table: {}", newMetadata.getTableName());
        return sb.toString();
    }

    /**
     * Generates a DROP changeset for an entity being deleted.
     * Drop order:
     * 1. FK constraints + MANY_TO_MANY join tables
     * 2. User-defined indexes on main table
     * 3. Attachments indexes
     * 4. Attachments table
     * 5. Attachments sequence
     * 6. Main table
     * 7. Main table sequence
     */
    public String generateDropScript(JpaEntityMetadata metadata) {

        StringBuilder sb = new StringBuilder();
        appendHeader(sb);

        String uid       = shortUid();
        String tableName = metadata.getTableName();

        // 1. Drop FK constraints and MANY_TO_MANY join tables
        appendDropForeignKeys(sb, metadata,
            "drop-fk-" + tableName + "-" + uid);

        // 2. Drop user-defined indexes on main table
        appendDropIndexes(sb, metadata,
            "drop-idx-" + tableName + "-" + uid);

        // 3. Drop attachments table, its indexes, and its sequence
        if (metadata.isContainsAttachments()) {
            String attTable = attachmentsTableName(metadata);

            // Drop attachments indexes before dropping the table
            appendDropAttachmentIndexes(sb, attTable, uid);

            // Drop attachments table — cascadeConstraints drops FK to main table
            sb.append(indent(4))
                .append("<changeSet id=\"drop-table-").append(attTable).append("-").append(uid)
                .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
            sb.append(indent(8))
                .append("<dropTable tableName=\"").append(attTable)
                .append("\" cascadeConstraints=\"true\"/>\n");
            sb.append(indent(4)).append("</changeSet>\n\n");

            // Drop attachments sequence
            sb.append(indent(4))
                .append("<changeSet id=\"drop-seq-").append(attTable).append("-").append(uid)
                .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
            sb.append(indent(8))
                .append("<dropSequence sequenceName=\"").append(attTable).append("_seq\"/>\n");
            sb.append(indent(4)).append("</changeSet>\n\n");
        }

        // 4. Drop main table — cascadeConstraints handles any remaining constraints
        sb.append(indent(4))
            .append("<changeSet id=\"drop-table-").append(tableName).append("-").append(uid)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<dropTable tableName=\"").append(tableName)
            .append("\" cascadeConstraints=\"true\"/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");

        // 5. Drop main table sequence — after table, sequence has no dependents
        sb.append(indent(4))
            .append("<changeSet id=\"drop-seq-").append(tableName).append("-").append(uid)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<dropSequence sequenceName=\"").append(tableName).append("_seq\"/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");

        appendFooter(sb);

        logger.debug("Generated DROP script for table: {}", tableName);
        return sb.toString();
    }

    // ── CREATE TABLE helpers ───────────────────────────────────────────────────

    private void appendCreateTable(StringBuilder sb, JpaEntityMetadata metadata) {

        String tableName   = metadata.getTableName();
        String seqName     = tableName + "_seq";
        String changesetId = "create-table-" + tableName + "-" + shortUid();

        sb.append(indent(4))
            .append("<changeSet id=\"").append(changesetId)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");

        // Sequence BEFORE table — defaultValueSequenceNext requires it to exist first
        sb.append(indent(8))
            .append("<createSequence sequenceName=\"").append(seqName)
            .append("\" startValue=\"1\" incrementBy=\"1\"/>\n");

        sb.append(indent(8))
            .append("<createTable tableName=\"").append(tableName).append("\">\n");

        // id driven by sequence — no autoIncrement to avoid implicit {table}_id_seq
        appendIdColumn(sb, tableName, seqName);

        // Audit columns
        appendColumn(sb, "created_by_user_name",  "VARCHAR(100)",             false, null, null, tableName);
        appendColumn(sb, "modified_by_user_name", "VARCHAR(100)",             true,  null, null, tableName);
        appendColumn(sb, "created_date_time",     "TIMESTAMP WITH TIME ZONE", false, null, null, tableName);
        appendColumn(sb, "modified_date_time",    "TIMESTAMP WITH TIME ZONE", true,  null, null, tableName);

        // User-defined columns
        for (AttributeMetadata attr : metadata.getAttributes()) {
            appendColumn(sb,
                attr.getColumnName(),
                resolveSqlType(attr),
                attr.isNullable(),
                attr.getDefaultValue(),
                buildColumnConstraints(attr),
                tableName);
        }

        sb.append(indent(8)).append("</createTable>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    private void appendAttachmentsTable(StringBuilder sb, JpaEntityMetadata metadata) {

        if (!metadata.isContainsAttachments()) return;

        String attTable    = attachmentsTableName(metadata);
        String seqName     = attTable + "_seq";
        String changesetId = "create-table-" + attTable + "-" + shortUid();

        sb.append(indent(4))
            .append("<changeSet id=\"").append(changesetId)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");

        // Sequence BEFORE table
        sb.append(indent(8))
            .append("<createSequence sequenceName=\"").append(seqName)
            .append("\" startValue=\"1\" incrementBy=\"1\"/>\n");

        sb.append(indent(8))
            .append("<createTable tableName=\"").append(attTable).append("\">\n");

        appendIdColumn(sb, attTable, seqName);

        appendColumn(sb, "record_id",             "BIGINT",                   false, null, null,          attTable);
        appendColumn(sb, "uuid",                  "VARCHAR(36)",              false, null, null,          attTable);
        appendColumn(sb, "s3_path",               "VARCHAR(1000)",            false, null, null,          attTable);
        appendColumn(sb, "file_name",             "VARCHAR(500)",             true,  null, null,          attTable);
        appendColumn(sb, "file_size",             "BIGINT",                   true,  null, null,          attTable);
        appendColumn(sb, "content_type",          "VARCHAR(200)",             true,  null, null,          attTable);
        appendColumn(sb, "created_by_user_name",  "VARCHAR(100)",             false, null, null,          attTable);
        appendColumn(sb, "modified_by_user_name", "VARCHAR(100)",             true,  null, null,          attTable);
        appendColumn(sb, "created_date_time",     "TIMESTAMP WITH TIME ZONE", false, null, null,          attTable);
        appendColumn(sb, "modified_date_time",    "TIMESTAMP WITH TIME ZONE", true,  null, null,          attTable);

        sb.append(indent(8)).append("</createTable>\n");

        // FK to parent table
        sb.append(indent(8)).append("<addForeignKeyConstraint\n");
        sb.append(indent(12))
            .append("constraintName=\"fk_").append(attTable).append("_record_id\"\n");
        sb.append(indent(12))
            .append("baseTableName=\"").append(attTable).append("\"\n");
        sb.append(indent(12)).append("baseColumnNames=\"record_id\"\n");
        sb.append(indent(12))
            .append("referencedTableName=\"").append(metadata.getTableName()).append("\"\n");
        sb.append(indent(12)).append("referencedColumnNames=\"id\"\n");
        sb.append(indent(12)).append("onDelete=\"CASCADE\"/>\n");

        // Index on record_id for FK lookup performance
        sb.append(indent(8))
            .append("<createIndex indexName=\"idx_").append(attTable).append("_record_id\"\n");
        sb.append(indent(12))
            .append("tableName=\"").append(attTable).append("\">\n");
        sb.append(indent(12)).append("<column name=\"record_id\"/>\n");
        sb.append(indent(8)).append("</createIndex>\n");

        // Unique index on uuid for deduplication
        sb.append(indent(8))
            .append("<createIndex indexName=\"idx_").append(attTable)
            .append("_uuid\" unique=\"true\"\n");
        sb.append(indent(12))
            .append("tableName=\"").append(attTable).append("\">\n");
        sb.append(indent(12)).append("<column name=\"uuid\"/>\n");
        sb.append(indent(8)).append("</createIndex>\n");

        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    /**
     * @param attributes passed explicitly so alter path can pass newMeta.getAttributes()
     *                   without creating a hollow temp entity
     */
    private void appendIndexChangesets(StringBuilder sb,
        JpaEntityMetadata metadata,
        Set<AttributeMetadata> attributes,
        String prefix) {
        for (IndexMetadata idx : metadata.getIndexes()) {

            String changesetId = prefix + "-index-" + metadata.getTableName()
                + "-" + idx.getName() + "-" + shortUid();

            // Actual index name in DB: {tableName}_{indexName}
            String indexName = metadata.getTableName() + "_" + idx.getName();

            sb.append(indent(4))
                .append("<changeSet id=\"").append(changesetId)
                .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
            sb.append(indent(8))
                .append("<createIndex indexName=\"").append(indexName).append("\"\n");
            sb.append(indent(12))
                .append("tableName=\"").append(metadata.getTableName()).append("\"");
            if (idx.isUnique()) sb.append(" unique=\"true\"");
            sb.append(">\n");

            for (String colName : idx.getAttributeNames()) {
                String resolvedCol = resolveColumnName(attributes, colName);
                sb.append(indent(12))
                    .append("<column name=\"").append(resolvedCol).append("\"/>\n");
            }

            sb.append(indent(8)).append("</createIndex>\n");
            sb.append(indent(4)).append("</changeSet>\n\n");
        }
    }

    private void appendRelationshipForeignKeys(StringBuilder sb,
        JpaEntityMetadata metadata,
        String prefix) {
        for (RelationshipMetadata rel : metadata.getRelationships()) {
            if (rel.getType() == RelationshipType.MANY_TO_MANY) {
                appendManyToManyJoinTable(sb, metadata, rel, prefix);
            } else if (rel.getType() == RelationshipType.MANY_TO_ONE
                || rel.getType() == RelationshipType.ONE_TO_ONE) {
                appendForeignKey(sb, metadata, rel, prefix);
            }
            // ONE_TO_MANY FK lives on the other side — nothing to add here
        }
    }

    private void appendForeignKey(StringBuilder sb,
        JpaEntityMetadata metadata,
        RelationshipMetadata rel,
        String prefix) {

        String fkColumn    = StringUtils.hasText(rel.getJoinColumnName())
            ? rel.getJoinColumnName()
            : rel.getName() + "_id";
        String changesetId = prefix + "-fk-" + metadata.getTableName()
            + "-" + fkColumn + "-" + shortUid();

        sb.append(indent(4))
            .append("<changeSet id=\"").append(changesetId)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");

        // Add FK column only if not already declared as a user-defined attribute
        boolean columnAlreadyDeclared = metadata.getAttributes().stream()
            .anyMatch(a -> a.getColumnName().equals(fkColumn));

        if (!columnAlreadyDeclared) {
            sb.append(indent(8))
                .append("<addColumn tableName=\"").append(metadata.getTableName()).append("\">\n");
            sb.append(indent(12))
                .append("<column name=\"").append(fkColumn).append("\" type=\"BIGINT\">\n");
            sb.append(indent(16)).append("<constraints nullable=\"true\"/>\n");
            sb.append(indent(12)).append("</column>\n");
            sb.append(indent(8)).append("</addColumn>\n");
        }

        sb.append(indent(8)).append("<addForeignKeyConstraint\n");
        sb.append(indent(12))
            .append("constraintName=\"fk_").append(metadata.getTableName())
            .append("_").append(fkColumn).append("\"\n");
        sb.append(indent(12))
            .append("baseTableName=\"").append(metadata.getTableName()).append("\"\n");
        sb.append(indent(12))
            .append("baseColumnNames=\"").append(fkColumn).append("\"\n");
        sb.append(indent(12))
            .append("referencedTableName=\"").append(toSnakeCase(rel.getTargetEntity())).append("\"\n");
        sb.append(indent(12)).append("referencedColumnNames=\"id\"");

        if (rel.isComposition() || rel.isCascade()) {
            sb.append("\n").append(indent(12)).append("onDelete=\"CASCADE\"");
        }
        sb.append("/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    private void appendManyToManyJoinTable(StringBuilder sb,
        JpaEntityMetadata metadata,
        RelationshipMetadata rel,
        String prefix) {

        String joinTable = StringUtils.hasText(rel.getRelationshipTableName())
            ? rel.getRelationshipTableName()
            : metadata.getTableName() + "_" + toSnakeCase(rel.getTargetEntity());

        String ownerCol  = StringUtils.hasText(rel.getJoinColumnName())
            ? rel.getJoinColumnName()
            : metadata.getTableName() + "_id";

        String targetCol = StringUtils.hasText(rel.getInverseJoinColumnName())
            ? rel.getInverseJoinColumnName()
            : toSnakeCase(rel.getTargetEntity()) + "_id";

        String changesetId = prefix + "-join-table-" + joinTable + "-" + shortUid();

        sb.append(indent(4))
            .append("<changeSet id=\"").append(changesetId)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<createTable tableName=\"").append(joinTable).append("\">\n");

        appendColumn(sb, ownerCol,  "BIGINT", false, null, null, joinTable);
        appendColumn(sb, targetCol, "BIGINT", false, null, null, joinTable);

        for (AttributeMetadata ja : rel.getJoinAttributes()) {
            appendColumn(sb,
                ja.getColumnName(), resolveSqlType(ja),
                ja.isNullable(), ja.getDefaultValue(),
                null, joinTable);
        }

        sb.append(indent(8)).append("</createTable>\n");

        // Composite PK on join table
        sb.append(indent(8))
            .append("<addPrimaryKey tableName=\"").append(joinTable).append("\"\n");
        sb.append(indent(12))
            .append("columnNames=\"").append(ownerCol).append(", ").append(targetCol).append("\"\n");
        sb.append(indent(12))
            .append("constraintName=\"pk_").append(joinTable).append("\"/>\n");

        // FK to owner table
        sb.append(indent(8))
            .append("<addForeignKeyConstraint constraintName=\"fk_")
            .append(joinTable).append("_owner\"\n");
        sb.append(indent(12))
            .append("baseTableName=\"").append(joinTable)
            .append("\" baseColumnNames=\"").append(ownerCol).append("\"\n");
        sb.append(indent(12))
            .append("referencedTableName=\"").append(metadata.getTableName())
            .append("\" referencedColumnNames=\"id\"/>\n");

        // FK to target table
        sb.append(indent(8))
            .append("<addForeignKeyConstraint constraintName=\"fk_")
            .append(joinTable).append("_target\"\n");
        sb.append(indent(12))
            .append("baseTableName=\"").append(joinTable)
            .append("\" baseColumnNames=\"").append(targetCol).append("\"\n");
        sb.append(indent(12))
            .append("referencedTableName=\"").append(toSnakeCase(rel.getTargetEntity()))
            .append("\" referencedColumnNames=\"id\"/>\n");

        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    // ── ALTER helpers ──────────────────────────────────────────────────────────

    private void appendAlterTableColumns(StringBuilder sb,
        JpaEntityMetadata oldMeta,
        JpaEntityMetadata newMeta) {

        Set<AttributeMetadata> oldAttrs = oldMeta.getAttributes();
        Set<AttributeMetadata> newAttrs = newMeta.getAttributes();

        // 1. Drop FK constraints on columns being removed — must happen before dropColumn
        for (AttributeMetadata oldAttr : oldAttrs) {
            boolean stillExists = newAttrs.stream()
                .anyMatch(n -> n.getColumnName().equals(oldAttr.getColumnName()));
            if (!stillExists) {
                // Check if this column has a FK constraint referencing it
                oldMeta.getRelationships().stream()
                    .filter(rel -> rel.getType() == RelationshipType.MANY_TO_ONE
                        || rel.getType() == RelationshipType.ONE_TO_ONE)
                    .filter(rel -> {
                        String fkCol = StringUtils.hasText(rel.getJoinColumnName())
                            ? rel.getJoinColumnName()
                            : rel.getName() + "_id";
                        return fkCol.equals(oldAttr.getColumnName());
                    })
                    .forEach(rel -> {
                        String fkCol  = StringUtils.hasText(rel.getJoinColumnName())
                            ? rel.getJoinColumnName() : rel.getName() + "_id";
                        String fkName = "fk_" + oldMeta.getTableName() + "_" + fkCol;
                        String csId   = "pre-drop-fk-" + fkName + "-" + shortUid();

                        sb.append(indent(4))
                            .append("<changeSet id=\"").append(csId)
                            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                        sb.append(indent(8))
                            .append("<dropForeignKeyConstraint baseTableName=\"")
                            .append(oldMeta.getTableName())
                            .append("\" constraintName=\"").append(fkName).append("\"/>\n");
                        sb.append(indent(4)).append("</changeSet>\n\n");
                    });
            }
        }

        // 2. Add new columns
        for (AttributeMetadata newAttr : newAttrs) {
            boolean exists = oldAttrs.stream()
                .anyMatch(o -> o.getColumnName().equals(newAttr.getColumnName()));
            if (!exists) {
                String changesetId = "alter-add-col-" + newMeta.getTableName()
                    + "-" + newAttr.getColumnName() + "-" + shortUid();

                sb.append(indent(4))
                    .append("<changeSet id=\"").append(changesetId)
                    .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                sb.append(indent(8))
                    .append("<addColumn tableName=\"").append(newMeta.getTableName()).append("\">\n");
                appendColumn(sb,
                    newAttr.getColumnName(), resolveSqlType(newAttr),
                    newAttr.isNullable(), newAttr.getDefaultValue(),
                    buildColumnConstraints(newAttr), newMeta.getTableName());
                sb.append(indent(8)).append("</addColumn>\n");
                sb.append(indent(4)).append("</changeSet>\n\n");
            }
        }

        // 3. Modify changed columns
        for (AttributeMetadata newAttr : newAttrs) {
            oldAttrs.stream()
                .filter(o -> o.getColumnName().equals(newAttr.getColumnName()))
                .findFirst()
                .ifPresent(oldAttr -> {
                    boolean typeChanged     = !resolveSqlType(oldAttr).equals(resolveSqlType(newAttr));
                    boolean nullableChanged = oldAttr.isNullable() != newAttr.isNullable();

                    if (typeChanged || nullableChanged) {
                        String changesetId = "alter-modify-col-" + newMeta.getTableName()
                            + "-" + newAttr.getColumnName() + "-" + shortUid();

                        sb.append(indent(4))
                            .append("<changeSet id=\"").append(changesetId)
                            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");

                        if (typeChanged) {
                            sb.append(indent(8))
                                .append("<modifyDataType tableName=\"")
                                .append(newMeta.getTableName()).append("\"\n");
                            sb.append(indent(12))
                                .append("columnName=\"").append(newAttr.getColumnName()).append("\"\n");
                            sb.append(indent(12))
                                .append("newDataType=\"").append(resolveSqlType(newAttr)).append("\"/>\n");
                        }

                        if (nullableChanged) {
                            if (newAttr.isNullable()) {
                                sb.append(indent(8))
                                    .append("<dropNotNullConstraint tableName=\"")
                                    .append(newMeta.getTableName())
                                    .append("\" columnName=\"").append(newAttr.getColumnName())
                                    .append("\"/>\n");
                            } else {
                                sb.append(indent(8))
                                    .append("<addNotNullConstraint tableName=\"")
                                    .append(newMeta.getTableName())
                                    .append("\" columnName=\"").append(newAttr.getColumnName())
                                    .append("\"/>\n");
                            }
                        }

                        sb.append(indent(4)).append("</changeSet>\n\n");
                    }
                });
        }

        // 4. Drop removed columns
        for (AttributeMetadata oldAttr : oldAttrs) {
            boolean stillExists = newAttrs.stream()
                .anyMatch(n -> n.getColumnName().equals(oldAttr.getColumnName()));
            if (!stillExists) {
                String changesetId = "alter-drop-col-" + newMeta.getTableName()
                    + "-" + oldAttr.getColumnName() + "-" + shortUid();

                sb.append(indent(4))
                    .append("<changeSet id=\"").append(changesetId)
                    .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                sb.append(indent(8))
                    .append("<dropColumn tableName=\"").append(newMeta.getTableName()).append("\"\n");
                sb.append(indent(12))
                    .append("columnName=\"").append(oldAttr.getColumnName()).append("\"/>\n");
                sb.append(indent(4)).append("</changeSet>\n\n");
            }
        }
    }

    private void appendAlterAttachmentsTable(StringBuilder sb,
        JpaEntityMetadata oldMeta,
        JpaEntityMetadata newMeta) {

        boolean wasAttachments = oldMeta.isContainsAttachments();
        boolean isAttachments  = newMeta.isContainsAttachments();

        if (!wasAttachments && isAttachments) {
            // Newly enabled — create the attachments table
            appendAttachmentsTable(sb, newMeta);
        }
        // Intentionally no drop when isAttachments goes false —
        // attachments table is never dropped automatically to prevent data loss.
        // A manual drop-artifacts operation is required.
    }

    private void appendAlterIndexes(StringBuilder sb,
        JpaEntityMetadata oldMeta,
        JpaEntityMetadata newMeta) {

        // Drop indexes that no longer exist OR have changed (unique flag or columns)
        for (IndexMetadata oldIdx : oldMeta.getIndexes()) {
            boolean dropped = newMeta.getIndexes().stream()
                .noneMatch(n -> n.getName().equals(oldIdx.getName()));

            boolean changed = !dropped && newMeta.getIndexes().stream()
                .filter(n -> n.getName().equals(oldIdx.getName()))
                .anyMatch(n -> n.isUnique() != oldIdx.isUnique()
                    || !n.getAttributeNames().equals(oldIdx.getAttributeNames()));

            if (dropped || changed) {
                String actualIndexName = oldMeta.getTableName() + "_" + oldIdx.getName();
                appendDropSingleIndex(sb, newMeta.getTableName(), actualIndexName);
            }
        }

        // Create new indexes OR recreate changed ones
        for (IndexMetadata newIdx : newMeta.getIndexes()) {
            boolean isNew = oldMeta.getIndexes().stream()
                .noneMatch(o -> o.getName().equals(newIdx.getName()));

            boolean wasChanged = !isNew && oldMeta.getIndexes().stream()
                .filter(o -> o.getName().equals(newIdx.getName()))
                .anyMatch(o -> o.isUnique() != newIdx.isUnique()
                    || !o.getAttributeNames().equals(newIdx.getAttributeNames()));

            if (isNew || wasChanged) {
                JpaEntityMetadata holder = new JpaEntityMetadata();
                holder.setTableName(newMeta.getTableName());
                holder.getIndexes().add(newIdx);
                appendIndexChangesets(sb, holder, newMeta.getAttributes(), "alter");
            }
        }
    }

    private void appendAlterRelationshipForeignKeys(StringBuilder sb,
        JpaEntityMetadata oldMeta,
        JpaEntityMetadata newMeta) {

        // Drop removed relationships
        for (RelationshipMetadata oldRel : oldMeta.getRelationships()) {
            boolean stillExists = newMeta.getRelationships().stream()
                .anyMatch(n -> n.getName().equals(oldRel.getName()));

            if (!stillExists) {
                switch (oldRel.getType()) {
                    case MANY_TO_ONE, ONE_TO_ONE -> {
                        String fkCol  = StringUtils.hasText(oldRel.getJoinColumnName())
                            ? oldRel.getJoinColumnName()
                            : oldRel.getName() + "_id";
                        String fkName = "fk_" + oldMeta.getTableName() + "_" + fkCol;
                        String csId   = "alter-drop-fk-" + fkName + "-" + shortUid();

                        sb.append(indent(4))
                            .append("<changeSet id=\"").append(csId)
                            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                        sb.append(indent(8))
                            .append("<dropForeignKeyConstraint baseTableName=\"")
                            .append(oldMeta.getTableName())
                            .append("\" constraintName=\"").append(fkName).append("\"/>\n");
                        sb.append(indent(4)).append("</changeSet>\n\n");

                        // Drop the orphaned FK column if it was not a user-defined attribute
                        boolean wasUserDefined = oldMeta.getAttributes().stream()
                            .anyMatch(a -> a.getColumnName().equals(fkCol));
                        if (!wasUserDefined) {
                            String dropColId = "alter-drop-fk-col-" + fkCol + "-" + shortUid();
                            sb.append(indent(4))
                                .append("<changeSet id=\"").append(dropColId)
                                .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                            sb.append(indent(8))
                                .append("<dropColumn tableName=\"")
                                .append(oldMeta.getTableName()).append("\"\n");
                            sb.append(indent(12))
                                .append("columnName=\"").append(fkCol).append("\"/>\n");
                            sb.append(indent(4)).append("</changeSet>\n\n");
                        }
                    }
                    case MANY_TO_MANY -> {
                        String joinTable = StringUtils.hasText(oldRel.getRelationshipTableName())
                            ? oldRel.getRelationshipTableName()
                            : oldMeta.getTableName() + "_"
                            + toSnakeCase(oldRel.getTargetEntity());
                        String csId = "alter-drop-join-" + joinTable + "-" + shortUid();

                        sb.append(indent(4))
                            .append("<changeSet id=\"").append(csId)
                            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                        sb.append(indent(8))
                            .append("<dropTable tableName=\"").append(joinTable)
                            .append("\" cascadeConstraints=\"true\"/>\n");
                        sb.append(indent(4)).append("</changeSet>\n\n");
                    }
                    case ONE_TO_MANY -> {
                        // FK lives on the other side — nothing to drop here
                    }
                }
            }
        }

        // Add new relationships
        for (RelationshipMetadata newRel : newMeta.getRelationships()) {
            boolean isNew = oldMeta.getRelationships().stream()
                .noneMatch(o -> o.getName().equals(newRel.getName()));
            if (isNew) {
                JpaEntityMetadata holder = new JpaEntityMetadata();
                holder.setTableName(newMeta.getTableName());
                holder.setAttributes(newMeta.getAttributes());
                holder.getRelationships().add(newRel);
                appendRelationshipForeignKeys(sb, holder, "alter");
            }
        }
    }

    // ── DROP helpers ───────────────────────────────────────────────────────────

    private void appendDropForeignKeys(StringBuilder sb,
        JpaEntityMetadata metadata,
        String changesetIdBase) {
        int i = 0;
        for (RelationshipMetadata rel : metadata.getRelationships()) {
            switch (rel.getType()) {
                case MANY_TO_MANY -> {
                    String joinTable = StringUtils.hasText(rel.getRelationshipTableName())
                        ? rel.getRelationshipTableName()
                        : metadata.getTableName() + "_"
                        + toSnakeCase(rel.getTargetEntity());
                    sb.append(indent(4))
                        .append("<changeSet id=\"").append(changesetIdBase).append("-").append(i++)
                        .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                    sb.append(indent(8))
                        .append("<dropTable tableName=\"").append(joinTable)
                        .append("\" cascadeConstraints=\"true\"/>\n");
                    sb.append(indent(4)).append("</changeSet>\n\n");
                }
                case MANY_TO_ONE, ONE_TO_ONE -> {
                    String fkCol  = StringUtils.hasText(rel.getJoinColumnName())
                        ? rel.getJoinColumnName() : rel.getName() + "_id";
                    String fkName = "fk_" + metadata.getTableName() + "_" + fkCol;
                    sb.append(indent(4))
                        .append("<changeSet id=\"").append(changesetIdBase).append("-").append(i++)
                        .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
                    sb.append(indent(8))
                        .append("<dropForeignKeyConstraint baseTableName=\"")
                        .append(metadata.getTableName())
                        .append("\" constraintName=\"").append(fkName).append("\"/>\n");
                    sb.append(indent(4)).append("</changeSet>\n\n");
                }
                case ONE_TO_MANY -> {
                    // FK lives on the other side — nothing to drop here
                }
            }
        }
    }

    private void appendDropIndexes(StringBuilder sb,
        JpaEntityMetadata metadata,
        String changesetIdBase) {
        int i = 0;
        for (IndexMetadata idx : metadata.getIndexes()) {
            String actualIndexName = metadata.getTableName() + "_" + idx.getName();
            String changesetId     = changesetIdBase + "-" + i++;
            appendDropSingleIndex(sb, metadata.getTableName(), actualIndexName, changesetId);
        }
    }

    /**
     * Drops the two fixed indexes always created on every attachments table.
     */
    private void appendDropAttachmentIndexes(StringBuilder sb,
        String attTable,
        String uid) {

        sb.append(indent(4))
            .append("<changeSet id=\"drop-att-idx-").append(attTable)
            .append("-record-").append(uid)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<dropIndex indexName=\"idx_").append(attTable).append("_record_id\"\n");
        sb.append(indent(12))
            .append("tableName=\"").append(attTable).append("\"/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");

        sb.append(indent(4))
            .append("<changeSet id=\"drop-att-idx-").append(attTable)
            .append("-uuid-").append(uid)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<dropIndex indexName=\"idx_").append(attTable).append("_uuid\"\n");
        sb.append(indent(12))
            .append("tableName=\"").append(attTable).append("\"/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    private void appendDropSingleIndex(StringBuilder sb, String tableName, String indexName) {
        appendDropSingleIndex(sb, tableName, indexName,
            "drop-index-" + indexName + "-" + shortUid());
    }

    private void appendDropSingleIndex(StringBuilder sb,
        String tableName,
        String indexName,
        String changesetId) {
        sb.append(indent(4))
            .append("<changeSet id=\"").append(changesetId)
            .append("\" author=\"dynamic-entity\" failOnError=\"true\">\n");
        sb.append(indent(8))
            .append("<dropIndex indexName=\"").append(indexName).append("\"\n");
        sb.append(indent(12))
            .append("tableName=\"").append(tableName).append("\"/>\n");
        sb.append(indent(4)).append("</changeSet>\n\n");
    }

    // ── Low-level XML helpers ──────────────────────────────────────────────────

    private void appendHeader(StringBuilder sb) {
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<databaseChangeLog\n");
        sb.append("    xmlns=\"http://www.liquibase.org/xml/ns/dbchangelog\"\n");
        sb.append("    xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n");
        sb.append("    xsi:schemaLocation=\"http://www.liquibase.org/xml/ns/dbchangelog\n");
        sb.append("        http://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-4.20.xsd\">\n\n");
    }

    private void appendFooter(StringBuilder sb) {
        sb.append("</databaseChangeLog>\n");
    }

    /**
     * Appends the id column using defaultValueSequenceNext — no autoIncrement.
     * Extracted to avoid duplication between appendCreateTable and appendAttachmentsTable.
     */
    private void appendIdColumn(StringBuilder sb, String tableName, String seqName) {
        sb.append(indent(12))
            .append("<column name=\"id\" type=\"BIGINT\"")
            .append(" defaultValueSequenceNext=\"").append(seqName).append("\">\n");
        sb.append(indent(16))
            .append("<constraints nullable=\"false\"")
            .append(" primaryKey=\"true\"")
            .append(" primaryKeyName=\"pk_").append(tableName).append("\"/>\n");
        sb.append(indent(12)).append("</column>\n");
    }

    /**
     * Appends a regular column — no autoIncrement, no primaryKey.
     * constraintsSummary is optional — pass null if no extra constraints.
     */
    private void appendColumn(StringBuilder sb, String name, String type,
        boolean nullable, Object defaultValue,
        String constraintsSummary, String tableName) {

        sb.append(indent(12))
            .append("<column name=\"").append(name)
            .append("\" type=\"").append(type).append("\"");

        if (defaultValue != null && StringUtils.hasText(defaultValue.toString())) {
            sb.append(" defaultValue=\"")
                .append(xmlEscape(defaultValue.toString())).append("\"");
        }
        sb.append(">\n");

        sb.append(indent(16))
            .append("<constraints nullable=\"").append(nullable).append("\"");
        if (StringUtils.hasText(constraintsSummary)
            && constraintsSummary.contains("UNIQUE")) {
            sb.append(" unique=\"true\"");
        }
        sb.append("/>\n");

        sb.append(indent(12)).append("</column>\n");
    }

    // ── Utilities ──────────────────────────────────────────────────────────────

    private String resolveSqlType(AttributeMetadata attr) {
        return switch (attr.getDataType().toUpperCase()) {
            case "STRING", "VARCHAR" -> {
                int len = (attr.getMaxLength() != null && attr.getMaxLength() > 0)
                    ? attr.getMaxLength() : 255;
                yield "VARCHAR(" + len + ")";
            }
            case "TEXT"                             -> "TEXT";
            case "LONG", "BIGINT"                   -> "BIGINT";
            case "INTEGER", "INT"                   -> "INTEGER";
            case "BOOLEAN", "BOOL"                  -> "BOOLEAN";
            case "DOUBLE", "FLOAT"                  -> "DOUBLE PRECISION";
            case "NUMERIC", "DECIMAL", "BIGDECIMAL" -> {
                int p = (attr.getPrecision() != null) ? attr.getPrecision() : 18;
                int s = (attr.getScale()     != null) ? attr.getScale()     : 4;
                yield "NUMERIC(" + p + "," + s + ")";
            }
            case "DATE"                             -> "DATE";
            case "TIME"                             -> "TIME";
            case "TIMESTAMP", "INSTANT",
                 "LOCALDATETIME"                    -> "TIMESTAMP WITH TIME ZONE";
            case "UUID"                             -> "UUID";
            case "BLOB", "BYTEA"                    -> "BYTEA";
            default                                 -> attr.getDataType();
        };
    }

    private String buildColumnConstraints(AttributeMetadata attr) {
        List<String> parts = new ArrayList<>();
        if (attr.isUniqueColumn()) parts.add("UNIQUE");
        return String.join(" ", parts);
    }

    private String resolveColumnName(Set<AttributeMetadata> attributes,
        String attributeName) {
        return attributes.stream()
            .filter(a -> a.getName().equals(attributeName)
                || a.getColumnName().equals(attributeName))
            .map(AttributeMetadata::getColumnName)
            .findFirst()
            .orElse(attributeName);
    }

    private String attachmentsTableName(JpaEntityMetadata metadata) {
        return metadata.getTableName() + "_attachments";
    }

    private String toSnakeCase(String camelCase) {
        if (!StringUtils.hasText(camelCase)) return camelCase;
        return camelCase
            .replaceAll("([A-Z])", "_$1")
            .toLowerCase()
            .replaceFirst("^_", "");
    }

    private String xmlEscape(String value) {
        if (value == null) return "";
        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;");
    }

    private String shortUid() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8);
    }

    private String indent(int spaces) {
        return " ".repeat(spaces);
    }

    // ── Validation ─────────────────────────────────────────────────────────────

    private void validate(JpaEntityMetadata metadata) {

        if (metadata.getIndexes() == null) return;

        for (IndexMetadata idx : metadata.getIndexes()) {
            for (String attrName : idx.getAttributeNames()) {
                boolean found = metadata.getAttributes().stream()
                    .anyMatch(a -> a.getName().equals(attrName)
                        || a.getColumnName().equals(attrName));
                if (!found) {
                    throw new InvalidEntityMetadataException(
                        "Index '" + idx.getName()
                            + "' references unknown attribute: " + attrName);
                }
            }
        }
    }
}