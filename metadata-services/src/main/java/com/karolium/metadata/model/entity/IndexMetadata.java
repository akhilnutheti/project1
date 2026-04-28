package com.karolium.metadata.model.entity;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IndexMetadata {

    /**
     * Name of the database index. Must be unique per table.
     */
    @NotBlank(message = "Index name is required")
    @Size(max = 100)
    private String name;

    /**
     * Ordered list of attribute (column) names that form the index.
     * Stored as a comma-separated string; resolved to actual columns at generation time.
     */
    @NotEmpty(message = "At least one attribute name is required for an index")
    @Builder.Default
    private Set<String> attributeNames = new LinkedHashSet<>();

    /**
     * Whether this is a UNIQUE index
     */
    private boolean unique = false;

    /**
     * Optional index type hint, e.g. "BTREE", "HASH". Defaults to DB default if null.
     */
    @Size(max = 20)
    private String indexType;
}
