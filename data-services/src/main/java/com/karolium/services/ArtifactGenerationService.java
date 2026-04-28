package com.karolium.services;

import com.karolium.dto.EntityArtifacts;
import com.karolium.dto.EntitySchemaRequest;

/**
 * Generates hbm.xml and Liquibase scripts from a schema request.
 */
public interface ArtifactGenerationService {
    EntityArtifacts generate(EntitySchemaRequest request);
}
