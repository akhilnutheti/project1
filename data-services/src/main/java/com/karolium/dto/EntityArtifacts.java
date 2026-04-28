package com.karolium.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EntityArtifacts {

    private final Long    metadataId;
    private final String  entityName;
    private final Integer version;
    private final String  changeType;
    private final String  liquibaseScript;
    private final String  hbmXml;
}
