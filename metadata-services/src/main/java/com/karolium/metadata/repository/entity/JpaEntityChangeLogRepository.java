package com.karolium.metadata.repository.entity;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.karolium.metadata.model.entity.JpaEntityChangeLog;

@Repository
public interface JpaEntityChangeLogRepository extends JpaRepository<JpaEntityChangeLog, Long> {

    List<JpaEntityChangeLog> findAllByMetadataIdOrderByVersionAsc(Long metadataId);

    /**
     * Returns the hbm_xml from the highest-version changelog row for a given entity.
     * Used by TenantSessionFactoryRegistry and TenantEMFRegistry to load the current
     * Hibernate mapping from the database instead of writing temp files to disk.
     * Returns empty if no row exists yet or all rows have NULL hbm_xml
     * @param metadataId id
     * @return id
     */
    @Query("""
        SELECT c.hbmXml FROM JpaEntityChangeLog c
        WHERE c.metadataId = :metadataId
          AND c.hbmXml IS NOT NULL
        ORDER BY c.version DESC
        LIMIT 1
        """)
    Optional<String> findLatestHbmXmlByMetadataId(
        @Param("metadataId") Long metadataId);
}