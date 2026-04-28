package com.karolium.metadata.util;

import java.util.Set;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class PageableBuilder {

    // whitelist of allowed sort fields
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
        "name", "createdAt", "updatedAt", "type", "version", "id", "createdBy", "updatedBy"
    );

    private static final String DEFAULT_SORT_FIELD = "createdAt";

    private PageableBuilder() {}

    public static Pageable of(int page, int size, String sortBy, String sortDir) {

        String safeSortBy = ALLOWED_SORT_FIELDS.contains(sortBy) ? sortBy : DEFAULT_SORT_FIELD;

        Sort sort = sortDir.equalsIgnoreCase("ASC")
            ? Sort.by(safeSortBy).ascending()
            : Sort.by(safeSortBy).descending();

        return PageRequest.of(page, size, sort);
    }
}