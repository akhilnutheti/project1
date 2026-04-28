package com.karolium.metadata.repository.metadata;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.karolium.metadata.model.MetadataHistory;

@Repository
public interface MetadataHistoryRepository extends JpaRepository<MetadataHistory, Long> {

    /** All archived versions for a given metadata record, ordered oldest → newest. */
    List<MetadataHistory> findAllByMetadataIdOrderByVersionAsc(Long metadataId);

    /** Paged archived versions for a given metadata record. */
    Page<MetadataHistory> findAllByMetadataId(Long metadataId, Pageable pageable);

    /** Retrieve a specific archived version of a metadata record. */
    Optional<MetadataHistory> findByMetadataIdAndVersion(Long metadataId, Integer version);

    /** Count how many archived versions exist for a metadata record. */
    long countByMetadataId(Long metadataId);
}
