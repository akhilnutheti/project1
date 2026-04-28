package com.karolium.metadata.model.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class JpaEntityMetadata {

    /**
     * Required on CREATE; not allowed to change on UPDATE (entity name is immutable after creation).
     * Logical/Java entity name (PascalCase recommended), e.g. "CustomerOrder"
     */
    @NotBlank(message = "Entity name is required")
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-z][A-Za-z0-9]*$",
        message = "Name must start with a letter and contain only letters and digits")
    private String name;

    /**
     * Physical table name in the database, e.g. "customer_orders"
     */
    @NotBlank(message = "Table name is required")
    @Size(max = 100)
    @Pattern(regexp = "^[a-z][a-z0-9_]*$",
        message = "Table name must be lowercase, start with a letter, and contain only letters, digits, or underscores")
    private String tableName;

    /**
     * Human-readable singular label, e.g. "Customer Order"
     */
    @NotBlank(message = "Display name is required")
    @Size(max = 200)
    private String displayName;

    /**
     * Human-readable plural label, e.g. "Customer Orders"
     */
    @Size(max = 200)
    private String pluralDisplayName;

    /**
     * Short plural name used in breadcrumbs / menus, e.g. "Orders"
     */
    @Size(max = 100)
    private String pluralShortName;

    /**
     * Short singular name used in buttons / labels, e.g. "Order"
     */
    @Size(max = 100)
    private String shortName;

    /**
     * Whether this entity stores file attachment UUIDs (S3).
     * When true, a companion <tableOrViewName>_attachments table is generated.
     */
    private boolean containsAttachments = false;

    @Builder.Default
    private Set<AttributeMetadata> attributes = new HashSet<>();

    @Builder.Default
    private Set<IndexMetadata> indexes = new HashSet<>();

    @Builder.Default
    private Set<RelationshipMetadata> relationships = new HashSet<>();

    // ---------------------------------------------------------------
    // Helper methods to keep the bidirectional links consistent
    // ---------------------------------------------------------------

    public void addAttribute(AttributeMetadata attribute) {
        this.attributes.add(attribute);
    }

    public void addIndex(IndexMetadata index) {
        this.indexes.add(index);
    }

    public void addRelationship(RelationshipMetadata relationship) {
        this.relationships.add(relationship);
    }
}
