package com.karolium.dto;


import com.karolium.util.models.entity.JpaEntityMetadata;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

/**
 * Inbound request from karolium-bff-service for any schema change operation.
 *
 * The Data Service owns all artifact generation (hbm.xml + Liquibase script).
 * BFF sends only the business model — never pre-generated XML.
 *
 * changeType drives which generator path is taken:
 *   CREATE_TABLE  → existingDefinition ignored, incomingDefinition used for full CREATE
 *   ALTER_TABLE   → both definitions required; diff drives ALTER script generation
 *   DROP_TABLE    → existingDefinition used for DROP, incomingDefinition ignored
 */
@Data
public class EntitySchemaRequest {

    @NotNull(message = "metadataId is required")
    private Long metadataId;

    @NotBlank(message = "entityName is required")
    private String entityName;

    @NotNull(message = "version is required")
    @Positive(message = "version must be positive")
    private Integer version;

    @NotBlank(message = "changeType is required")
    private String changeType;

    /**
     * The entity definition before the change.
     * Required for ALTER_TABLE (diff source) and DROP_TABLE.
     * Ignored for CREATE_TABLE.
     */
    @Valid
    private JpaEntityMetadata existingDefinition;

    /**
     * The entity definition after the change.
     * Required for CREATE_TABLE and ALTER_TABLE.
     * Ignored for DROP_TABLE.
     */
    @Valid
    private JpaEntityMetadata incomingDefinition;
}