package com.karolium.metadata.mapper;

import com.karolium.metadata.dto.response.MetadataSummaryResponse;
import org.springframework.stereotype.Component;

import com.karolium.metadata.dto.response.MetadataHistoryResponse;
import com.karolium.metadata.dto.response.MetadataHistoryResponseSummary;
import com.karolium.metadata.dto.response.MetadataResponse;
import com.karolium.metadata.model.Metadata;
import com.karolium.metadata.model.MetadataHistory;

/**
 * Simple object mapper for Metadata and MetadataHistory using builder pattern
 */
@Component
public class MetadataMapper {

    public MetadataResponse toResponse(Metadata metadata) {
        if (metadata == null) return null;

        return MetadataResponse.builder()
            .id(metadata.getId())
            .name(metadata.getName())
            .type(metadata.getType())
            .version(metadata.getVersion())
            .definition(metadata.getDefinition())
            .frozenByUser(metadata.isFrozenByUser())
            .frozenByRecaster(metadata.isFrozenByRecaster())
            .cacheable(metadata.isCacheable())
            .ttlInMillies(metadata.getTtlInMillies())
            .personallyIdentifiable(metadata.isPersonallyIdentifiable())
            .createdBy(metadata.getCreatedBy())
            .createdAt(metadata.getCreatedAt())
            .updatedBy(metadata.getUpdatedBy())
            .updatedAt(metadata.getUpdatedAt())
            .build();
    }

    public MetadataSummaryResponse toResponseSummary(Metadata metadata) {
        if (metadata == null) return null;

        return MetadataSummaryResponse.builder()
            .id(metadata.getId())
            .name(metadata.getName())
            .type(metadata.getType())
            .version(metadata.getVersion())
            .frozenByUser(metadata.isFrozenByUser())
            .frozenByRecaster(metadata.isFrozenByRecaster())
            .cacheable(metadata.isCacheable())
            .ttlInMillies(metadata.getTtlInMillies())
            .personallyIdentifiable(metadata.isPersonallyIdentifiable())
            .createdBy(metadata.getCreatedBy())
            .createdAt(metadata.getCreatedAt())
            .updatedBy(metadata.getUpdatedBy())
            .updatedAt(metadata.getUpdatedAt())
            .build();
    }

    public MetadataHistoryResponse toHistoryResponse(MetadataHistory metadataHistory) {
        if (metadataHistory == null) return null;

        return MetadataHistoryResponse.builder()
            .id(metadataHistory.getId())
            .metadataId(metadataHistory.getMetadata().getId())
            .name(metadataHistory.getName())
            .type(metadataHistory.getType())
            .version(metadataHistory.getVersion())
            .definition(metadataHistory.getDefinition())
            .createdBy(metadataHistory.getCreatedBy())
            .createdAt(metadataHistory.getCreatedAt())
            .archivedBy(metadataHistory.getArchivedBy())
            .archivedAt(metadataHistory.getArchivedAt())
            .build();
    }

    public MetadataHistoryResponseSummary toHistoryResponseSummary(MetadataHistory metadataHistory) {
        if (metadataHistory == null) return null;

        return MetadataHistoryResponseSummary.builder()
            .id(metadataHistory.getId())
            .metadataId(metadataHistory.getMetadata().getId())
            .name(metadataHistory.getName())
            .type(metadataHistory.getType())
            .version(metadataHistory.getVersion())
            .createdBy(metadataHistory.getCreatedBy())
            .createdAt(metadataHistory.getCreatedAt())
            .archivedBy(metadataHistory.getArchivedBy())
            .archivedAt(metadataHistory.getArchivedAt())
            .build();
    }
}