package com.karolium.util.models.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Stores every Liquibase changeset applied to a dynamic entity.
 * Also stores the hbm.xml mapping that was active at that version,
 * so both DDL history and Hibernate mapping history are fully auditable
 * and reconstruct from the database — no filesystem temp files needed.
 * Stored in: {tenantSchema}.entity_changelogs
 *
 */
@Entity
@Table(name = "dynamic_entity_changelogs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DynamicEntityChangeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dynamic_entity_changelogs_seq")
    @SequenceGenerator(name = "dynamic_entity_changelogs_seq", sequenceName = "dynamic_entity_changelogs_id_seq", allocationSize = 1)
    private Long id;

    @Column(name = "metadata_id", nullable = false)
    private Long metadataId;

    @Column(name = "version", nullable = false)
    private Integer version;

    @Column(name = "changeset_xml", nullable = false, columnDefinition = "TEXT")
    private String changesetXml;

    @Column(name = "hbm_xml", columnDefinition = "TEXT")
    private String hbmXml;

    /** CREATE_TABLE, ADD_COLUMN, etc. */
    @Column(name = "change_type", nullable = false, length = 50)
    private String changeType;

    @CreationTimestamp
    @Column(name = "applied_at", nullable = false, updatable = false)
    private LocalDateTime appliedAt;

    @Column(name = "applied_by", length = 255)
    private String appliedBy;
}