package com.karolium.metadata.repository.metadata;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.model.Metadata;

@Repository
public interface MetadataRepository extends JpaRepository<Metadata, Long> {

    /** Find a non-deleted metadata by its ID. */
    Optional<Metadata> findByIdAndDeletedFalse(Long id);

    /** Check whether a non-deleted record with the given name exists. */
    boolean existsByNameAndDeletedFalse(String name);

    /** Check whether a non-deleted record with the given name exists. */
    boolean existsByNameAndTypeAndDeletedFalse(String name, MetadataType type);

    /** Check whether a non-deleted record with the given name and type exists. */
    Optional<Metadata> findByNameAndTypeAndDeletedFalse(String name, MetadataType type);

    /** Check for duplicates by name, excluding a specific ID (useful during updates). */
    boolean existsByNameAndDeletedFalseAndIdNot(String name, Long id);

    /** Page through all non-deleted metadata records. */
    Page<Metadata> findAllByDeletedFalse(Pageable pageable);

    /** Page through non-deleted metadata records filtered by type. */
    List<Metadata> findAllByTypeAndDeletedFalse(MetadataType type);

    /** Search non-deleted metadata by name. */
    @Query("SELECT m FROM Metadata m WHERE m.deleted = false " +
        "AND (:name = '' OR LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
        "AND (:type IS NULL OR m.type = :type)")
    Page<Metadata> searchMetadata(
        @Param("name") String name,
        @Param("type") MetadataType type,
        Pageable pageable
    );

    List<Metadata> findByDeletedFalseAndType(MetadataType type);

    List<Metadata> findByDeletedFalse();

}
