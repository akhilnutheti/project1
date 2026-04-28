package com.karolium.metadata.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.exception.MetadataFrozenException;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents a Metadata definition.
 *
 * <p>Lifecycle rules:
 * <ul>
 *   <li>On CREATE  → version = 1, stored here.</li>
 *   <li>On UPDATE  → current row is copied to MetadataHistory first,
 *                    then this row is updated and version is incremented.</li>
 *   <li>On DELETE  → soft-delete only (deleted = true, deletedAt/deletedBy populated).</li>
 * </ul>
 */
@Entity
@Table(name = "metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Metadata extends JpaBaseEntity
    implements Freezable {

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 50)
    private MetadataType type;

    @Column(name = "version", nullable = false)
    @Builder.Default
    private Integer version = 1;

    /**
     * The full metadata definition stored as a JSONB column.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "definition", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> definition;

    // ── Soft Delete ────────────────────────────────────────────────────────────

    @Column(name = "deleted", nullable = false)
    @Builder.Default
    private boolean deleted = false;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @Column(name = "deleted_by", length = 255)
    private String deletedBy;

    // ── Relationship ───────────────────────────────────────────────────────────

    /**
     * All archived versions of this metadata, ordered oldest → newest.
     */
    @OneToMany(mappedBy = "metadata", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @OrderBy("version ASC")
    @Builder.Default
    private Set<MetadataHistory> history = new HashSet<>();

    // Freezable fields
    @Column(name = "frozen_by_user", nullable = false)
    private boolean frozenByUser = false;

    @Column(name = "frozen_by_recaster", nullable = false)
    private boolean frozenByRecaster = false;

    // Cacheable fields
    @Column(name = "cacheable", nullable = false)
    private boolean cacheable = false;

    @Column(name = "ttl_in_millies")
    private long ttlInMillies = 0L;

    // PersonallyIdentifiable fields
    @Column(name = "personally_identifiable", nullable = false)
    private boolean personallyIdentifiable = false;

    @Override
    public void freezeByRecaster() {
        frozenByRecaster = true;
    }

    @Override
    public void unfreezeByRecaster() {
        frozenByRecaster = false;
    }

    @Override
    public void freeze() {
        if(this.frozenByUser) {
            throw new MetadataFrozenException(getFrozenByLabel());
        }
        this.frozenByUser = true;
    }

    @Override
    public void unFreeze() {
        frozenByUser = false;
    }

    @Override
    public boolean isFrozenByUserOrRecaster() {
        return (frozenByRecaster || frozenByUser);
    }

    public String getFrozenByLabel() {

        if (isFrozenByUser() && isFrozenByRecaster()) return (getUpdatedBy() + " and System");
        if (isFrozenByUser()) return getUpdatedBy();
        return "System";
    }

}

