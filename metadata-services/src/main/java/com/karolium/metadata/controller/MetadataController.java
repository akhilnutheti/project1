package com.karolium.metadata.controller;

import com.karolium.metadata.config.ClientConfig;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.cloud.client.discovery.DiscoveryClient;
    import org.springframework.data.domain.PageRequest;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.DeleteMapping;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.PutMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestParam;
    import org.springframework.web.bind.annotation.RestController;

import com.karolium.metadata.dto.request.MetadataRequest;
import com.karolium.metadata.dto.response.MetadataHistoryResponse;
import com.karolium.metadata.dto.response.MetadataHistoryResponseSummary;
import com.karolium.metadata.dto.response.MetadataResponse;
import com.karolium.metadata.dto.response.MetadataSummaryResponse;
import com.karolium.metadata.dto.response.PagedResponse;
import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.mapper.MetadataMapper;
import com.karolium.metadata.model.Metadata;
import com.karolium.metadata.services.MetadataService;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;

/**
 * REST controller exposing CRUD and history endpoints for Metadata.
 *
 * <pre>
 * Base path: /karolium/metadata
 *
 * POST   /                           → create
 * GET    /                           → list (paged, filterable)
 * GET    /{id}                       → get by id
 * PUT    /{id}                       → update (archives current version)
 * DELETE /{id}                       → soft-delete
 * GET    /{id}/history               → list all archived versions (paged)
 * GET    /{id}/history/{version}     → get specific archived version
 * </pre>
 */
@RestController
@RequestMapping("/i/metadata")
@RequiredArgsConstructor
public class MetadataController {

    @Autowired
    private DiscoveryClient discoveryClient;

    private final MetadataService metadataService;
    private final MetadataMapper metadataMapper;

    @Autowired
    private ClientConfig config;

    public String load() {
        return String.format(config.getMessage()    , "", "");
    }

    //  CREATE
    /**
     * Create a new Metadata record.
     * Returns 201 Created with the persisted resource.
     */
    @PostMapping
    public ResponseEntity<MetadataResponse> create( @Valid @RequestBody MetadataRequest request) {

        MetadataResponse response = metadataService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MetadataSummaryResponse>> getAll(MetadataType type) {
        return ResponseEntity.status(HttpStatus.OK).body(metadataService.getAll(type));
    }

    //  READ
    /**
     * List all non-deleted Metadata records.
     * Supports optional filtering by name (partial, case-insensitive) and type,
     * plus standard Spring pagination / sorting query params.
     *
     * @param name   optional partial name filter
     * @param type   optional exact type filter (DYNAMIC_QUERY | API_DEFINITION | SCHEMA_CONFIG)
     * @param page   zero-based page index (default: 0)
     * @param size   page size (default: 20)
     * @param sortBy field to sort by (default: createdAt)
     * @param sortDir ASC or DESC (default: DESC)
     */
//    @GetMapping
//    public ResponseEntity<PagedResponse<MetadataResponseSummary>> getAll(
//        @RequestParam(required = false, defaultValue = "") String name,
//        @RequestParam(required = false, defaultValue = "") MetadataType type,
//        @RequestParam(defaultValue = "0") int page,
//        @RequestParam(defaultValue = "20") int size,
//        @RequestParam(defaultValue = "createdAt") String sortBy,
//        @RequestParam(defaultValue = "DESC") String sortDir) {
//
//        Sort sort = sortDir.equalsIgnoreCase("ASC")
//            ? Sort.by(sortBy).ascending()
//            : Sort.by(sortBy).descending();
//
//        Pageable pageable = PageRequest.of(page, size, sort);
//        return ResponseEntity.ok(metadataService.getAll(name, type, pageable));
//    }

    /**
     * Retrieve a single non-deleted Metadata record by its ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MetadataResponse> getById(@PathVariable Long id) {

        return ResponseEntity.ok(metadataService.getById(id));
    }

    /**
     * Retrieve a single non-deleted Metadata record by its Name and Type.
     */
    @GetMapping("/{name}/{type}")
    public ResponseEntity<MetadataResponse> getByNameAndType(@PathVariable String name, @PathVariable String type) {

        return ResponseEntity.ok(metadataService.getByNameAndType(name, type));
    }


    @GetMapping("/type/{type}")
    public ResponseEntity<List<MetadataSummaryResponse>> getAllByType(@PathVariable String type) {

        return ResponseEntity.status(HttpStatus.OK).body(metadataService.getAllByType(type));
    }

    //  UPDATE
    /**
     * Update an existing Metadata record.
     * The current version is archived to Metadata_History before the update is applied.
     * The version counter is incremented automatically.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MetadataResponse> update(
        @PathVariable Long id,
        @Valid @RequestBody MetadataRequest request) {
        return ResponseEntity.ok(metadataService.update(id, request));
    }

    /**
     * Validates the incoming metadata request
     */
    @PutMapping("/{id}/validate")
    public ResponseEntity<MetadataResponse> validate(
        @PathVariable Long id,
        @Valid @RequestBody MetadataRequest request) {
        return ResponseEntity.ok(metadataMapper.toResponse(metadataService.validateUpdateRequest(id, request)));
    }

    //  DELETE (soft)
    /**
     * Soft-delete a Metadata record.
     * Sets deleted=true, deletedAt, and deletedBy. The record remains in the database.
     * Returns 204 No Content on success.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        metadataService.delete(id);
        return ResponseEntity.noContent().build();
    }

    //  HISTORY / ARCHIVE
    /**
     * List all archived versions of a Metadata record, paged and sorted by version ascending.
     *
     * @param id   the ID of the Metadata record
     * @param page zero-based page index (default: 0)
     * @param size page size (default: 20)
     */
    @GetMapping("/{id}/history")
    public ResponseEntity<PagedResponse<MetadataHistoryResponseSummary>> getHistory(
        @PathVariable Long id,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("version").ascending());
        return ResponseEntity.ok(metadataService.getHistory(id, pageable));
    }

    /**
     * Retrieve a specific archived version of a Metadata record.
     *
     * @param id      the ID of the Metadata record
     * @param version the version number to retrieve
     */
    @GetMapping("/{id}/history/{version}")
    public ResponseEntity<MetadataHistoryResponse> getHistoryByVersion(
        @PathVariable Long id,
        @PathVariable Integer version) {
        return ResponseEntity.ok(metadataService.getHistoryByVersion(id, version));
    }

    //  Freeze/Unfreeze

    /**
     * Freeze Metadata by User
     * Returns 204 No Content on success.
     */
    @PutMapping("/{id}/freeze")
    public ResponseEntity<Void> freezeByUser(@PathVariable Long id) {

        metadataService.updateFreezeStatus(id, true);
        return ResponseEntity.noContent().build();
    }

    /**
     * Unfreeze Metadata by User
     * Returns 204 No Content on success.
     */
    @DeleteMapping("/{id}/freeze")
    public ResponseEntity<Void> unfreezeByUser(@PathVariable Long id) {

        metadataService.updateFreezeStatus(id, false);
        return ResponseEntity.noContent().build();
    }


}
