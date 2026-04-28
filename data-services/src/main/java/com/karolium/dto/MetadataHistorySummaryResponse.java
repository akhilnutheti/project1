package com.karolium.dto;

import java.time.Instant;

import com.karolium.util.enums.MetadataType;

import lombok.Builder;

/**
 * Response DTO representing a single archived version of a Metadata record.
 */
@Builder
public record MetadataHistorySummaryResponse(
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
