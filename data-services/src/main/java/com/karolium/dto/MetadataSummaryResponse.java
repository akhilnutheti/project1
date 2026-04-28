package com.karolium.dto;

import java.time.Instant;

import com.karolium.util.enums.MetadataType;

import lombok.Builder;

/**
 * Response DTO representing the current state of a Metadata record.
 */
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