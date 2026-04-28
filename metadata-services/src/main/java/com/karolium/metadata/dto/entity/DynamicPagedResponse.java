package com.karolium.metadata.dto.entity;

import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Getter;

/**
 * Paged response for dynamic entity queries.
 */
@Getter
@Builder
public class DynamicPagedResponse {

    private List<Map<String, Object>> content;
    private int                       page;
    private int                       size;
    private long                      totalElements;
    private int                       totalPages;
    private boolean                   last;
}
