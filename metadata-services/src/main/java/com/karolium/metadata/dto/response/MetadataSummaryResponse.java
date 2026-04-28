package com.karolium.metadata.dto.response;

import java.time.Instant;

import com.karolium.metadata.enums.MetadataType;

import lombok.Builder;

/**
 * Response DTO representing the current state of a Metadata record.
 */
@Builder
public record MetadataSummaryResponse(
    Long id,
    String name,
    MetadataType type,
    Integer version,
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