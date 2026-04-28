package com.karolium.metadata.mapper;

import org.springframework.stereotype.Component;

import com.karolium.metadata.model.entity.AttributeMetadata;
import com.karolium.metadata.model.entity.IndexMetadata;
import com.karolium.metadata.model.entity.JpaEntityMetadata;
import com.karolium.metadata.model.entity.RelationshipMetadata;

/**
 * Manual mapper for all JpaEntityMetadata-related objects using the builder pattern.
 */
@Component
public class EntityMetadataMapper {

    // =========================================================================
    // JpaEntityMetadata
    // =========================================================================

    /**
     * Merges an update request into an existing JpaEntityMetadata entity.
     * 'name' is intentionally NOT updated — it is immutable after creation.
     * audit fields, and child collections are NOT touched.
     */
    public void updateEntity(JpaEntityMetadata request, JpaEntityMetadata entity) {
        if (request == null || entity == null) return;

        entity.setTableName(request.getTableName());
        entity.setDisplayName(request.getDisplayName());
        entity.setPluralDisplayName(request.getPluralDisplayName());
        entity.setPluralShortName(request.getPluralShortName());
        entity.setShortName(request.getShortName());
        entity.setContainsAttachments(request.isContainsAttachments());
    }

    // =========================================================================
    // AttributeMetadata
    // =========================================================================

    /**
     * Maps a request to a new AttributeMetadata entity.
     * 'id', 'entityMetadata', and audit fields are NOT set here.
     */
    public AttributeMetadata toAttributeEntity(AttributeMetadata request) {
        if (request == null) return null;

        return AttributeMetadata.builder()
            .name(request.getName())
            .columnName(request.getColumnName())
            .dataType(request.getDataType())
            .maxLength(request.getMaxLength())
            .precision(request.getPrecision())
            .scale(request.getScale())
            .defaultValue(request.getDefaultValue())
            .displayName(request.getDisplayName())
            .nullable(request.isNullable())
            .uniqueColumn(request.isUniqueColumn())
            .build();
    }

    /**
     * Merges a request into an existing AttributeMetadata entity.
     * 'entityMetadata' and audit fields are NOT touched.
     */
    public void updateAttributeEntity(AttributeMetadata request, AttributeMetadata entity) {
        if (request == null || entity == null) return;

        entity.setName(request.getName());
        entity.setColumnName(request.getColumnName());
        entity.setDataType(request.getDataType());
        entity.setMaxLength(request.getMaxLength());
        entity.setPrecision(request.getPrecision());
        entity.setScale(request.getScale());
        entity.setDefaultValue(request.getDefaultValue());
        entity.setDisplayName(request.getDisplayName());
        entity.setNullable(request.isNullable());
        entity.setUniqueColumn(request.isUniqueColumn());
    }

    // IndexMetadata

    /**
     * Maps a request to a new IndexMetadata entity.
     * 'id', 'entityMetadata', and audit fields are NOT set here.
     */
    public IndexMetadata toIndexEntity(IndexMetadata request) {
        if (request == null) return null;

        return IndexMetadata.builder()
            .name(request.getName())
            .attributeNames(request.getAttributeNames())
            .unique(request.isUnique())
            .indexType(request.getIndexType())
            .build();
    }

    /**
     * Merges a request into an existing IndexMetadata entity.
     * 'entityMetadata' and audit fields are NOT touched.
     */
    public void updateIndexEntity(IndexMetadata request, IndexMetadata entity) {
        if (request == null || entity == null) return;

        entity.setName(request.getName());
        entity.setAttributeNames(request.getAttributeNames());
        entity.setUnique(request.isUnique());
        entity.setIndexType(request.getIndexType());
    }

    // =========================================================================
    // RelationshipMetadata
    // =========================================================================

    /**
     * Maps a request to a new RelationshipMetadata entity.
     * 'id', 'entityMetadata', 'joinAttributes', and audit fields are NOT set here.
     */
    public RelationshipMetadata toRelationshipEntity(RelationshipMetadata request) {
        if (request == null) return null;

        return RelationshipMetadata.builder()
            .name(request.getName())
            .type(request.getType())
            .bidirectional(request.isBidirectional())
            .composition(request.isComposition())
            .targetEntity(request.getTargetEntity())
            .cascade(request.isCascade())
            .relationshipTableName(request.getRelationshipTableName())
            .joinColumnName(request.getJoinColumnName())
            .inverseJoinColumnName(request.getInverseJoinColumnName())
            .mappedBy(request.getMappedBy())
            .fetchType(request.getFetchType())
            .build();
    }

    /**
     * Merges a request into an existing RelationshipMetadata entity.
     * 'entityMetadata', 'joinAttributes', and audit fields are NOT touched.
     */
    public void updateRelationshipEntity(RelationshipMetadata request, RelationshipMetadata entity) {
        if (request == null || entity == null) return;

        entity.setName(request.getName());
        entity.setType(request.getType());
        entity.setBidirectional(request.isBidirectional());
        entity.setComposition(request.isComposition());
        entity.setTargetEntity(request.getTargetEntity());
        entity.setCascade(request.isCascade());
        entity.setRelationshipTableName(request.getRelationshipTableName());
        entity.setJoinColumnName(request.getJoinColumnName());
        entity.setInverseJoinColumnName(request.getInverseJoinColumnName());
        entity.setMappedBy(request.getMappedBy());
        entity.setFetchType(request.getFetchType());
    }
}