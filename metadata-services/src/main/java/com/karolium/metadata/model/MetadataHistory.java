package com.karolium.metadata.model;

import java.time.Instant;
import java.util.Map;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.karolium.metadata.enums.MetadataType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Archives a previous version of a {@link Metadata} record.
 *
 * <p>A new row is inserted here every time a Metadata record is updated,
 * capturing the state <em>before</em> the update. The {@code version} field
 * corresponds to the version number that is being superseded.
 */
@Entity
@Table(name = "metadata_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetadataHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "metadata_history_seq")
    @SequenceGenerator(name = "metadata_history_seq", sequenceName = "metadata_history_id_seq", allocationSize = 1)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    /**
     * The owning Metadata record. This is the many side of the relationship.
     * FK column: metadata_history.metadata_id → metadata.id
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "metadata_id", nullable = false, updatable = false,
        foreignKey = @ForeignKey(name = "fk_metadata_history_metadata"))
    private Metadata metadata;

    /** Snapshot of the name at the time this version was active. */
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    /** Snapshot of the type at the time this version was active. */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 50)
    private MetadataType type;

    /** The version number being archived (e.g., 1 means "this is what v1 looked like"). */
    @Column(name = "version", nullable = false)
    private Integer version;

    /**
     * Full JSONB snapshot of the metadata definition as it was at this version.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "definition", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> definition;

    // ── Audit snapshot fields ──────────────────────────────────────────────────

    /** Who originally created this version of the metadata. */
    @Column(name = "created_by", nullable = false, length = 255)
    private String createdBy;

    /** When this version was originally created. */
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    /** User who triggered the update that made this version obsolete. */
    @Column(name = "archived_by", nullable = false, length = 255)
    private String archivedBy;

    /** Timestamp when this version was archived. */
    @Column(name = "archived_at", nullable = false)
    private Instant archivedAt;
}
