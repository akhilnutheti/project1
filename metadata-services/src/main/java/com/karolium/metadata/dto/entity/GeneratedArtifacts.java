package com.karolium.metadata.dto.entity;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class GeneratedArtifacts {
    private String entityName;
    private String liquibaseScript;
    private String hbmXml;
}
