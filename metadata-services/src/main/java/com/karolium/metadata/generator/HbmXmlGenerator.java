package com.karolium.metadata.generator;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.karolium.metadata.exception.InvalidEntityMetadataException;
import com.karolium.metadata.model.entity.AttributeMetadata;
import com.karolium.metadata.model.entity.JpaEntityMetadata;
import com.karolium.metadata.model.entity.RelationshipMetadata;
import com.karolium.metadata.logging.CustomLogger;

/**
 * Generates a Hibernate hbm.xml (XML mapping) for a dynamic entity.
 *
 * Uses entity-name instead of class name throughout — dynamic entities have
 * no backing Java class. Hibernate's dynamic-map entity mode is used, meaning
 * all instances are represented as Map<String, Object> at runtime.
 *
 * The generated hbm.xml is stored in jpa_entity_changelogs.hbm_xml and loaded
 * into TenantSessionFactoryRegistry via Configuration.addInputStream() at runtime.
 */
@Component
public class HbmXmlGenerator {

    private final CustomLogger logger = new CustomLogger(HbmXmlGenerator.class);

    /**
     * Generates the hbm.xml content for the given entity metadata.
     */
    public String generateHbmXml(JpaEntityMetadata metadata) {

        validateForHbm(metadata);

        StringBuilder sb = new StringBuilder();
        appendXmlHeader(sb);
        appendHibernateMapping(sb, metadata);

        logger.info("Generated hbm.xml for entity: {}, table: {}",
            metadata.getName(), metadata.getTableName());

        return sb.toString();
    }

    // ── Header ─────────────────────────────────────────────────────────────────

    private void appendXmlHeader(StringBuilder sb) {
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<!DOCTYPE hibernate-mapping PUBLIC\n");
        sb.append("    \"-//Hibernate/Hibernate Mapping DTD 3.0//EN\"\n");
        sb.append("    \"http://www.hibernate.org/dtd/hibernate-mapping-3.0.dtd\">\n\n");
    }

    // ── Root <hibernate-mapping> ───────────────────────────────────────────────

    private void appendHibernateMapping(StringBuilder sb, JpaEntityMetadata metadata) {

        // No package attribute — dynamic entities have no Java class to resolve
        sb.append("<hibernate-mapping>\n\n");
        appendClassMapping(sb, metadata);
        sb.append("</hibernate-mapping>\n");
    }

    // ── Table <class> mapping ──────────────────────────────────────────────────

    private void appendClassMapping(StringBuilder sb, JpaEntityMetadata metadata) {

        String entityName = metadata.getName();
        String tableName  = metadata.getTableName();

        // entity-name instead of name — tells Hibernate this is a dynamic-map entity
        // with no backing Java class. All instances are Map<String, Object>.
        sb.append(i(4)).append("<class entity-name=\"").append(entityName).append("\"\n");
        sb.append(i(12)).append("table=\"").append(tableName).append("\"\n");
        sb.append(i(12)).append("dynamic-insert=\"true\"\n");
        sb.append(i(12)).append("dynamic-update=\"true\">\n\n");

        appendIdMapping(sb, tableName);
        appendAuditProperties(sb);

        for (AttributeMetadata attr : metadata.getAttributes()) {
            appendPropertyMapping(sb, attr);
        }

        for (RelationshipMetadata rel : metadata.getRelationships()) {
            appendRelationshipMapping(sb, metadata, rel);
        }

        sb.append(i(4)).append("</class>\n\n");
    }

    // ── ID mapping ─────────────────────────────────────────────────────────────

    private void appendIdMapping(StringBuilder sb, String tableName) {

        sb.append(i(8)).append("<id name=\"id\" type=\"long\" column=\"id\">\n");
        sb.append(i(12)).append("<generator class=\"sequence\">\n");
        sb.append(i(16)).append("<param name=\"sequence_name\">")
            .append(tableName).append("_seq</param>\n");
        sb.append(i(16)).append("<param name=\"increment_size\">1</param>\n");
        sb.append(i(12)).append("</generator>\n");
        sb.append(i(8)).append("</id>\n\n");
    }

    // ── Audit properties (JpaBaseEntity fields) ────────────────────────────────

    private void appendAuditProperties(StringBuilder sb) {
        appendSimpleProperty(sb, "createdByUserName",  "created_by_user_name",  "string",  false, false);
        appendSimpleProperty(sb, "modifiedByUserName", "modified_by_user_name", "string",  true,  true);
        appendSimpleProperty(sb, "createdDateTime",    "created_date_time",     "timestamp", false, false);
        appendSimpleProperty(sb, "modifiedDateTime",   "modified_date_time",    "timestamp", true,  true);
        sb.append("\n");
    }

    private void appendSimpleProperty(StringBuilder sb, String name, String column,
        String type, boolean nullable, boolean updatable) {
        sb.append(i(8)).append("<property name=\"").append(name).append("\"\n");
        sb.append(i(16)).append("column=\"").append(column).append("\"\n");
        sb.append(i(16)).append("type=\"").append(type).append("\"\n");
        sb.append(i(16)).append("not-null=\"").append(!nullable).append("\"\n");
        if (!updatable) {
            sb.append(i(16)).append("update=\"false\"\n");
        }
        sb.append(i(16)).append("/>\n");
    }

    // ── User-defined property ──────────────────────────────────────────────────

    private void appendPropertyMapping(StringBuilder sb, AttributeMetadata attr) {

        String hbmType = resolveHibernateType(attr);

        sb.append(i(8)).append("<property name=\"").append(attr.getName()).append("\"\n");
        sb.append(i(16)).append("column=\"").append(attr.getColumnName()).append("\"\n");
        sb.append(i(16)).append("type=\"").append(hbmType).append("\"\n");
        sb.append(i(16)).append("not-null=\"").append(!attr.isNullable()).append("\"");

        if (attr.isUniqueColumn()) {
            sb.append("\n").append(i(16)).append("unique=\"true\"");
        }
        sb.append("/>\n");
    }


    // ── Relationship mappings ──────────────────────────────────────────────────

    private void appendRelationshipMapping(StringBuilder sb,
        JpaEntityMetadata ownerMeta,
        RelationshipMetadata rel) {
        switch (rel.getType()) {
            case MANY_TO_ONE  -> appendManyToOne(sb, rel);
            case ONE_TO_ONE   -> appendOneToOne(sb, rel);
            case ONE_TO_MANY  -> appendOneToMany(sb, rel);
            case MANY_TO_MANY -> appendManyToMany(sb, ownerMeta, rel);
        }
    }

    private void appendManyToOne(StringBuilder sb, RelationshipMetadata rel) {

        String fkCol      = StringUtils.hasText(rel.getJoinColumnName())
            ? rel.getJoinColumnName() : rel.getName() + "_id";
        String cascade    = buildCascade(rel);

        // entity-name instead of class — target is also a dynamic entity
        sb.append(i(8)).append("<many-to-one name=\"").append(rel.getName()).append("\"\n");
        sb.append(i(16)).append("entity-name=\"").append(rel.getTargetEntity()).append("\"\n");
        sb.append(i(16)).append("column=\"").append(fkCol).append("\"\n");
        sb.append(i(16)).append("fetch=\"").append(rel.getFetchType().toLowerCase()).append("\"");
        if (StringUtils.hasText(cascade)) {
            sb.append("\n").append(i(16)).append("cascade=\"").append(cascade).append("\"");
        }
        sb.append("/>\n\n");
    }

    private void appendOneToOne(StringBuilder sb, RelationshipMetadata rel) {

        String cascade = buildCascade(rel);

        if (StringUtils.hasText(rel.getMappedBy())) {
            // Inverse side
            sb.append(i(8)).append("<one-to-one name=\"").append(rel.getName()).append("\"\n");
            sb.append(i(16)).append("entity-name=\"").append(rel.getTargetEntity()).append("\"\n");
            sb.append(i(16)).append("property-ref=\"").append(rel.getMappedBy()).append("\"");
        } else {
            // Owning side — mapped as many-to-one with unique constraint
            String fkCol = StringUtils.hasText(rel.getJoinColumnName())
                ? rel.getJoinColumnName() : rel.getName() + "_id";
            sb.append(i(8)).append("<many-to-one name=\"").append(rel.getName()).append("\"\n");
            sb.append(i(16)).append("entity-name=\"").append(rel.getTargetEntity()).append("\"\n");
            sb.append(i(16)).append("column=\"").append(fkCol).append("\"\n");
            sb.append(i(16)).append("unique=\"true\"");
        }
        sb.append("\n").append(i(16))
            .append("fetch=\"").append(rel.getFetchType().toLowerCase()).append("\"");
        if (StringUtils.hasText(cascade)) {
            sb.append("\n").append(i(16)).append("cascade=\"").append(cascade).append("\"");
        }
        sb.append("/>\n\n");
    }

    private void appendOneToMany(StringBuilder sb, RelationshipMetadata rel) {

        String cascade = buildCascade(rel);

        sb.append(i(8)).append("<set name=\"").append(rel.getName()).append("\"\n");
        sb.append(i(16)).append("fetch=\"").append(rel.getFetchType().toLowerCase()).append("\"");
        if (StringUtils.hasText(cascade)) {
            sb.append("\n").append(i(16)).append("cascade=\"").append(cascade).append("\"");
        }
        sb.append("\n").append(i(16))
            .append("inverse=\"").append(!rel.isComposition()).append("\"");
        sb.append(">\n");

        if (StringUtils.hasText(rel.getJoinColumnName())) {
            sb.append(i(12)).append("<key column=\"")
                .append(rel.getJoinColumnName()).append("\"/>\n");
        } else if (StringUtils.hasText(rel.getMappedBy())) {
            sb.append(i(12)).append("<key property-ref=\"")
                .append(rel.getMappedBy()).append("\"/>\n");
        } else {
            sb.append(i(12)).append("<key column=\"")
                .append(rel.getName()).append("_id\"/>\n");
        }

        // entity-name instead of class
        sb.append(i(12)).append("<one-to-many entity-name=\"")
            .append(rel.getTargetEntity()).append("\"/>\n");
        sb.append(i(8)).append("</set>\n\n");
    }

    private void appendManyToMany(StringBuilder sb,
        JpaEntityMetadata ownerMeta,
        RelationshipMetadata rel) {

        String joinTable = StringUtils.hasText(rel.getRelationshipTableName())
            ? rel.getRelationshipTableName()
            : ownerMeta.getTableName() + "_" + toSnakeCase(rel.getTargetEntity());

        String ownerCol  = StringUtils.hasText(rel.getJoinColumnName())
            ? rel.getJoinColumnName()
            : ownerMeta.getTableName() + "_id";

        String targetCol = StringUtils.hasText(rel.getInverseJoinColumnName())
            ? rel.getInverseJoinColumnName()
            : toSnakeCase(rel.getTargetEntity()) + "_id";

        String  cascade   = buildCascade(rel);
        boolean isInverse = StringUtils.hasText(rel.getMappedBy());

        sb.append(i(8)).append("<set name=\"").append(rel.getName()).append("\"\n");
        sb.append(i(16)).append("table=\"").append(joinTable).append("\"\n");
        sb.append(i(16)).append("fetch=\"").append(rel.getFetchType().toLowerCase()).append("\"");
        if (isInverse) {
            sb.append("\n").append(i(16)).append("inverse=\"true\"");
        }
        if (StringUtils.hasText(cascade)) {
            sb.append("\n").append(i(16)).append("cascade=\"").append(cascade).append("\"");
        }
        sb.append(">\n");

        sb.append(i(12)).append("<key column=\"")
            .append(isInverse ? targetCol : ownerCol).append("\"/>\n");

        // entity-name instead of class
        sb.append(i(12)).append("<many-to-many entity-name=\"")
            .append(rel.getTargetEntity()).append("\"\n");
        sb.append(i(20)).append("column=\"")
            .append(isInverse ? ownerCol : targetCol).append("\"/>\n");

        sb.append(i(8)).append("</set>\n\n");
    }

    // ── Utilities ──────────────────────────────────────────────────────────────

    private String resolveHibernateType(AttributeMetadata attr) {

        return switch (attr.getDataType().toUpperCase()) {
            case "STRING", "VARCHAR", "TEXT"            -> "string";
            case "LONG", "BIGINT"                       -> "long";
            case "INTEGER", "INT"                       -> "integer";
            case "BOOLEAN", "BOOL"                      -> "boolean";
            case "DOUBLE"                               -> "double";
            case "FLOAT"                                -> "float";
            case "NUMERIC", "DECIMAL", "BIGDECIMAL"     -> "big_decimal";
            case "DATE"                                 -> "date";
            case "TIME"                                 -> "time";
            case "TIMESTAMP", "LOCALDATETIME"           -> "timestamp";
            case "INSTANT"                              -> "instant";
            case "UUID"                                 -> "uuid";
            case "BLOB", "BYTEA"                        -> "binary";
            default                                     -> "string";
        };
    }

    private String buildCascade(RelationshipMetadata rel) {
        if (rel.isComposition()) return "all,delete-orphan";
        if (rel.isCascade())     return "all";
        return "";
    }

    private String toSnakeCase(String camelCase) {
        if (!StringUtils.hasText(camelCase)) return camelCase;
        return camelCase
            .replaceAll("([A-Z])", "_$1")
            .toLowerCase()
            .replaceFirst("^_", "");
    }

    private String i(int spaces) {
        return " ".repeat(spaces);
    }

    // ── Validation ─────────────────────────────────────────────────────────────

    private void validateForHbm(JpaEntityMetadata metadata) {

        if (!StringUtils.hasText(metadata.getName())) {
            throw new InvalidEntityMetadataException(
                "Entity name is required to generate hbm.xml");
        }
        if (!StringUtils.hasText(metadata.getTableName())) {
            throw new InvalidEntityMetadataException(
                "Table name is required to generate hbm.xml");
        }
    }
}