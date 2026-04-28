package com.karolium.dto;

import java.util.List;

import lombok.Builder;

/**
 * Generic wrapper for paginated responses.
 */
@Builder
public record PagedResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {}
