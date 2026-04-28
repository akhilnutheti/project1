package com.karolium.metadata.model.entity;

import java.util.HashSet;
import java.util.Set;

import com.karolium.metadata.enums.RelationshipType;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class RelationshipMetadata {

    /**
     * Java field name for this relationship on the owning entity, e.g. "orders"
     */
    @NotBlank(message = "Relationship name is required")
    @Size(max = 100)
    private String name;

    /**
     * JPA relationship type
     */
    @NotNull(message = "Relationship type is required")
    private RelationshipType type;

    /**
     * Whether the relationship is mapped on both sides
     */
    private boolean bidirectional = false;

    /**
     * True for a composition (child lifecycle tied to parent — CascadeType.ALL + orphanRemoval)
     */
    private boolean composition = false;

    /**
     * Fully-qualified class name or simple entity name of the target entity
     */
    @NotBlank(message = "Target entity is required")
    @Size(max = 200)
    private String targetEntity;

    /**
     * Whether to cascade all operations (ignored when composition=true, which already implies cascade)
     */
    private boolean cascade = false;

    /**
     * For MANY_TO_MANY: the join table name. For ONE_TO_MANY / MANY_TO_ONE: can hold FK table reference.
     */
    @Size(max = 100)
    private String relationshipTableName;

    /**
     * The column name on the owning side that acts as foreign key.
     * For MANY_TO_MANY this is the join column pointing to the owner.
     */
    @Size(max = 100)
    private String joinColumnName;

    /**
     * For MANY_TO_MANY: the column in the join table that points to the target entity.
     */
    @Size(max = 100)
    private String inverseJoinColumnName;

    /**
     * The field name on the target entity's side (for bidirectional mappings), e.g. "customer"
     */
    @Size(max = 100)
    private String mappedBy;

    /**
     * Fetch strategy hint
     */
    @Pattern(regexp = "^(LAZY|EAGER)$", message = "Fetch type must be LAZY or EAGER")
    private String fetchType = "LAZY";

    /**
     * Extra join attributes for the relationship table (mainly MANY_TO_MANY with extra columns)
     */
    @Valid
    @Builder.Default
    private Set<AttributeMetadata> joinAttributes = new HashSet<>();
    //TODO Do we need entire attribute metadata or just names
}
