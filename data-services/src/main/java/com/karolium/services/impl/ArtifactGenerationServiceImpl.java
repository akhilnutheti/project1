package com.karolium.services.impl;



import org.springframework.stereotype.Service;

import com.karolium.dto.EntityArtifacts;
import com.karolium.dto.EntitySchemaRequest;
import com.karolium.exceptions.InvalidSchemaRequestException;
import com.karolium.util.generator.HbmXmlGenerator;
import com.karolium.util.generator.LiquibaseScriptGenerator;
import com.karolium.services.ArtifactGenerationService;
import com.karolium.util.logging.CustomLogger;

import lombok.RequiredArgsConstructor;

/**
 * Routes each changeType to the correct generator methods and assembles
 * the resulting EntityArtifacts.
 *
 * changeType → generator path:
 *   CREATE_TABLE  → generateCreateScript(incoming)  + generateHbmXml(incoming)
 *   ALTER_TABLE   → generateAlterScript(existing, incoming) + generateHbmXml(incoming)
 *   DROP_TABLE    → generateDropScript(existing)    + hbmXml=null
 */
@Service
@RequiredArgsConstructor
public class ArtifactGenerationServiceImpl implements ArtifactGenerationService {

    private final CustomLogger logger = new CustomLogger(ArtifactGenerationServiceImpl.class);

    private final LiquibaseScriptGenerator liquibaseScriptGenerator;
    private final HbmXmlGenerator hbmXmlGenerator;

    @Override
    public EntityArtifacts generate(EntitySchemaRequest request) {

        logger.info("Generating artifacts — entity: {}, changeType: {}",
            request.getEntityName(), request.getChangeType());

        EntityArtifacts artifacts = switch (request.getChangeType().toUpperCase()) {

            case "CREATE_TABLE" -> {
                requireField(request.getIncomingDefinition(), "incomingDefinition",
                    "CREATE_TABLE", request.getEntityName());
                yield EntityArtifacts.builder()
                    .metadataId(request.getMetadataId())
                    .entityName(request.getEntityName())
                    .version(request.getVersion())
                    .changeType(request.getChangeType())
                    .liquibaseScript(
                        liquibaseScriptGenerator.generateCreateScript(
                            request.getIncomingDefinition()))
                    .hbmXml(
                        hbmXmlGenerator.generateHbmXml(
                            request.getIncomingDefinition()))
                    .build();
            }

            case "ALTER_TABLE" -> {
                requireField(request.getExistingDefinition(), "existingDefinition",
                    "ALTER_TABLE", request.getEntityName());
                requireField(request.getIncomingDefinition(), "incomingDefinition",
                    "ALTER_TABLE", request.getEntityName());
                yield EntityArtifacts.builder()
                    .metadataId(request.getMetadataId())
                    .entityName(request.getEntityName())
                    .version(request.getVersion())
                    .changeType(request.getChangeType())
                    .liquibaseScript(
                        liquibaseScriptGenerator.generateAlterScript(
                            request.getExistingDefinition(),
                            request.getIncomingDefinition()))
                    .hbmXml(
                        hbmXmlGenerator.generateHbmXml(
                            request.getIncomingDefinition()))
                    .build();
            }

            case "DROP_TABLE" -> {
                requireField(request.getExistingDefinition(), "existingDefinition",
                    "DROP_TABLE", request.getEntityName());
                yield EntityArtifacts.builder()
                    .metadataId(request.getMetadataId())
                    .entityName(request.getEntityName())
                    .version(request.getVersion())
                    .changeType(request.getChangeType())
                    .liquibaseScript(
                        liquibaseScriptGenerator.generateDropScript(
                            request.getExistingDefinition()))
                    .hbmXml(null)
                    .build();
            }

            default -> throw new InvalidSchemaRequestException(
                "Unknown changeType: [" + request.getChangeType()
                    + "] for entity: " + request.getEntityName());
        };

        logger.info("Artifacts generated — entity: {}, changeType: {}",
            request.getEntityName(), request.getChangeType());

        return artifacts;
    }

    private void requireField(Object value, String fieldName,
        String changeType, String entityName) {

        if (value == null) {
            throw new InvalidSchemaRequestException(
                fieldName + " is required for changeType [" + changeType
                    + "] — entity: " + entityName);
        }
    }
}
