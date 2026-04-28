package com.karolium.metadata.services;

import com.karolium.metadata.exception.MetadataFrozenException;
import com.karolium.metadata.exception.MetadataNotFoundException;
import org.springframework.data.domain.Pageable;

import com.karolium.metadata.dto.request.MetadataRequest;
import com.karolium.metadata.dto.response.MetadataHistoryResponse;
import com.karolium.metadata.dto.response.MetadataHistoryResponseSummary;
import com.karolium.metadata.dto.response.MetadataResponse;
import com.karolium.metadata.dto.response.MetadataSummaryResponse;
import com.karolium.metadata.dto.response.PagedResponse;
import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.model.Metadata;

import java.util.List;

/**
 * Service contract for Metadata CRUD and history operations.
 */
public interface MetadataService {

    /**
     * Create a new Metadata record.
     * Version is initialised to 1.
     */
    MetadataResponse create(MetadataRequest request);

    List<MetadataSummaryResponse> getAll(MetadataType type);

    /**
     * Retrieve a non-deleted Metadata record by ID.
     *
     * @throws MetadataNotFoundException if not found or deleted
     */
    MetadataResponse getById(Long id);

    /**
     * Retrieve Metadata for internal processing
     *
     * @param id metadata id
     * @return metadata
     */
    Metadata getMetadata(Long id);

    /**
     * Retrieve a non-deleted Metadata record by Name and Type.
     *
     * @throws MetadataNotFoundException if not found or deleted
     */
    MetadataResponse getByNameAndType(String name, String type);

    /**
     * Retrieve a non-deleted Metadata record by Name and Type.
     *
     * @throws MetadataNotFoundException if not found or deleted
     */
    List<MetadataSummaryResponse> getAllByType(String type);

    /**
     * Page through all non-deleted Metadata records.
     * Optionally filter by name (partial, case-insensitive) and/or type.
     */
   // PagedResponse<MetadataResponseSummary> getAll(String name, MetadataType type, Pageable pageable);

    /**
     * Update an existing Metadata record.
     * <ol>
     *   <li>Archives the current version to MetadataHistory.</li>
     *   <li>Applies the new values and increments the version.</li>
     * </ol>
     *
     * @throws MetadataNotFoundException if not found or deleted
     * @throws MetadataFrozenException if metadata is frozen by user or recaster
     */
    MetadataResponse update(Long id, MetadataRequest request);

    /**
     * Soft-delete a Metadata record (sets deleted = true, deletedAt, deletedBy).
     *
     * @throws MetadataNotFoundException if not found or already deleted
     * @throws MetadataFrozenException if metadata is frozen by user or recaster
     */
    void delete(Long id);

    // ── History / Archive ─────────────────────────────────────────────────────

    /**
     * Retrieve all archived versions of a Metadata record, paged.
     *
     * @throws MetadataNotFoundException if the parent record is not found
     */
    PagedResponse<MetadataHistoryResponseSummary> getHistory(Long metadataId, Pageable pageable);

    /**
     * Retrieve a specific archived version of a Metadata record.
     *
     * @throws MetadataNotFoundException if the parent or version is not found
     */
    MetadataHistoryResponse getHistoryByVersion(Long metadataId, Integer version);

    /**
     * Freeze/Unfreeze the metadata. (User)
     *
     * @throws MetadataNotFoundException if not found or already deleted
     */
    void updateFreezeStatus(Long id, boolean freeze);

    /**
     * Check metadata exists with given name and type
     */
    boolean existsByNameAndType(String name, MetadataType type);

    /**
     * Validate update request for metadata
     */
    Metadata validateUpdateRequest(Long id, MetadataRequest request);

}
