package com.karolium.dto;

import java.time.Instant;
import java.util.Map;

import com.karolium.util.enums.MetadataType;

import lombok.Builder;
import lombok.With;

/**
 * Response DTO representing the current state of a Metadata record.
 */
@Builder
@With
public record MetadataResponse(
        Long id,
        String name,
        MetadataType type,
        Integer version,
        Map<String, Object> definition,
        boolean frozenByUser,
        boolean frozenByRecaster,
        boolean cacheable,
        long ttlInMillies,
        boolean personallyIdentifiable,
        String createdBy,
        Instant createdAt,
        String updatedBy,
        Instant updatedAt
) {}
