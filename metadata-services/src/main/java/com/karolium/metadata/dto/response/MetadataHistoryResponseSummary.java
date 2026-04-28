package com.karolium.metadata.dto.response;

import java.time.Instant;

import com.karolium.metadata.enums.MetadataType;

import lombok.Builder;

/**
 * Response DTO representing a single archived version of a Metadata record.
 */
@Builder
public record MetadataHistoryResponseSummary(
        Long id,
        Long metadataId,
        String name,
        MetadataType type,
        Integer version,
        String createdBy,
        Instant createdAt,
        String archivedBy,
        Instant archivedAt
) {}
