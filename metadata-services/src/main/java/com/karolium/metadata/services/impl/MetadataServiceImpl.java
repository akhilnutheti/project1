package com.karolium.metadata.services.impl;

import java.time.Instant;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.karolium.metadata.dto.request.MetadataRequest;
import com.karolium.metadata.dto.response.MetadataHistoryResponse;
import com.karolium.metadata.dto.response.MetadataHistoryResponseSummary;
import com.karolium.metadata.dto.response.MetadataResponse;
import com.karolium.metadata.dto.response.MetadataSummaryResponse;
import com.karolium.metadata.dto.response.PagedResponse;
import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.exception.MetadataAlreadyExistsException;
import com.karolium.metadata.exception.MetadataFrozenException;
import com.karolium.metadata.exception.MetadataNameMismatchException;
import com.karolium.metadata.exception.MetadataNotFoundException;
import com.karolium.metadata.exception.MetadataVersionMismatchException;
import com.karolium.metadata.mapper.MetadataMapper;
import com.karolium.metadata.model.Metadata;
import com.karolium.metadata.model.MetadataHistory;
import com.karolium.metadata.repository.metadata.MetadataHistoryRepository;
import com.karolium.metadata.repository.metadata.MetadataRepository;
import com.karolium.metadata.services.MetadataService;
import com.karolium.metadata.tenant.context.TenantContext;
import com.karolium.metadata.logging.CustomLogger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetadataServiceImpl implements MetadataService {

    private final CustomLogger logger = new CustomLogger(MetadataServiceImpl.class);
    
    private final MetadataRepository metadataRepository;
    private final MetadataHistoryRepository metadataHistoryRepository;
    private final MetadataMapper metadataMapper;

    //  CREATE
    @Override
    @Transactional
    public MetadataResponse create(MetadataRequest request) {

        logger.info("Creating metadata with name={}, type={}", request.getName(), request.getType());

        if (metadataRepository.existsByNameAndTypeAndDeletedFalse(request.getName(), request.getType())) {

            logger.error("Metadata already exists with the name:{}, type{}", request.getName(),
                request.getType().getDisplayName());
            throw new MetadataAlreadyExistsException(request.getName(), request.getType().toString());
        }

        Metadata metadata = Metadata.builder()
            .name(request.getName())
            .type(request.getType())
            .definition(request.getDefinition())
            .version(1)
            .deleted(false)
            .frozenByUser(request.isFrozenByUser())
            .frozenByRecaster(request.isFrozenByRecaster())
            .cacheable(request.isCacheable())
            .ttlInMillies(request.getTtlInMillies())
            .personallyIdentifiable(request.isPersonallyIdentifiable())
            .build();

        Metadata saved = metadataRepository.save(metadata);
        Map<String, Object> definition = saved.getDefinition();
        definition.put("id", saved.getId());
        definition.put("createdBy", saved.getCreatedBy());
        definition.put("createdAt", saved.getCreatedAt());
        definition.put("updatedBy", saved.getUpdatedBy());
        definition.put("updatedAt", saved.getUpdatedAt());
        definition.put("version", saved.getVersion());
        // TODO Need to handle the metadata fields insertion to definition as part of common code by Kavita Patil

        saved.setDefinition(definition);
        logger.info("Created metadata id={}, name={}, version=1", saved.getId(), saved.getName());

        return metadataMapper.toResponse(saved);
    }

    //  READ
    @Override
    @Transactional(readOnly = true)
    public MetadataResponse getById(Long id) {
        return metadataMapper.toResponse(findActiveById(id));
    }

    // Get Metadata for internal calls only
    @Transactional(readOnly = true)
    public Metadata getMetadata(Long id) {
        return findActiveById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public MetadataResponse getByNameAndType(String name, String type) {

        return metadataMapper.toResponse(metadataRepository.findByNameAndTypeAndDeletedFalse(name,
            MetadataType.fromValue(type)).orElseThrow(() -> new MetadataNotFoundException(name, type)));

    }

    @Override
    @Transactional(readOnly = true)
    public List<MetadataSummaryResponse> getAllByType(String type) {

        List<Metadata> result = metadataRepository.findAllByTypeAndDeletedFalse(MetadataType.fromValue(type));

        return result.stream().map(metadataMapper::toResponseSummary).filter(Objects::nonNull).toList();

    }

//    @Override
//    @Transactional(readOnly = true)
//    public PagedResponse<MetadataResponseSummary> getAll(String name, MetadataType type, Pageable pageable) {
//
//        if (null == name) name = "";
//        Page<Metadata> page = metadataRepository.searchMetadata(name, type, pageable);
//        return toPagedResponse(page.map(metadataMapper::toResponseSummary));
//    }


    @Override
    @Transactional(readOnly = true)
    public List<MetadataSummaryResponse> getAll(MetadataType type) {
        try {
            List<Metadata> metadataList = metadataRepository.findByDeletedFalseAndType(type);

            return metadataList.stream()
                    .map(metadataMapper::toResponseSummary)
                    .filter(Objects::nonNull)
                    .toList();

        } catch (MetadataNotFoundException ex) {
            throw ex; // ✅ propagate domain exception as-is
        } catch (Exception ex) {
            logger.error("Failed to fetch metadata record for type={}", type, ex);
            throw new IllegalStateException(
                    "Unable to fetch metadata record at this time",
                    ex
            );
        }
    }


    //  UPDATE  (archive current → apply new → bump version)
    @Override
    @Transactional
    public MetadataResponse update(Long id, MetadataRequest request) {

        logger.info("Updating metadata id={}", id);

        Metadata existing = validateUpdateRequest(id, request);

        // 1. Archive the CURRENT version before overwriting
        archiveCurrentVersion(existing);

        // 2. Apply new values and bump version
        existing.setName(request.getName());
        existing.setType(request.getType());
        existing.setDefinition(request.getDefinition());
        existing.setVersion(existing.getVersion() + 1);
        existing.setFrozenByUser(request.isFrozenByUser());
        existing.setFrozenByRecaster(request.isFrozenByRecaster());
        existing.setCacheable(request.isCacheable());
        existing.setTtlInMillies(request.getTtlInMillies());
        existing.setPersonallyIdentifiable(request.isPersonallyIdentifiable());

        Metadata updated = metadataRepository.save(existing);
        Map<String, Object> definition = updated.getDefinition();
        definition.put("id", updated.getId());
        definition.put("createdBy", updated.getCreatedBy());
        definition.put("createdAt", updated.getCreatedAt());
        definition.put("updatedBy", updated.getUpdatedBy());
        definition.put("updatedAt", updated.getUpdatedAt());
        definition.put("version", updated.getVersion());

        // TODO Need to handle the metadata fields insertion to definition as part of common code by Kavita Patil

        updated.setDefinition(definition);

        logger.info("Updated metadata id={}, new version={}", updated.getId(), updated.getVersion());

        return metadataMapper.toResponse(updated);
    }

    //  DELETE  (soft-delete only)
    @Override
    @Transactional
    public void delete(Long id) {

        logger.info("Soft-deleting metadata id={}", id);

        Metadata metadata = findActiveById(id);

        if (metadata.isFrozenByUserOrRecaster()) {

            logger.error("Metadata is frozen by '{}', cannot be deleted", metadata.getFrozenByLabel());
            throw new MetadataFrozenException(metadata.getFrozenByLabel());
        }

        String currentUser = resolveCurrentUser();

        metadata.setDeleted(true);
        metadata.setDeletedAt(Instant.now());
        metadata.setDeletedBy(currentUser);

        metadataRepository.save(metadata);
        logger.info("Soft-deleted metadata id={} by user={}", id, currentUser);
    }

    //  HISTORY / ARCHIVE
    @Override
    @Transactional(readOnly = true)
    public PagedResponse<MetadataHistoryResponseSummary> getHistory(Long metadataId, Pageable pageable) {
        if (!metadataRepository.existsById(metadataId)) {
            throw new MetadataNotFoundException(metadataId);
        }
        Page<MetadataHistory> page = metadataHistoryRepository.findAllByMetadataId(metadataId, pageable);
        return toPagedResponse(page.map(metadataMapper::toHistoryResponseSummary));
    }

    @Override
    @Transactional(readOnly = true)
    public MetadataHistoryResponse getHistoryByVersion(Long metadataId, Integer version) {
        MetadataHistory history = metadataHistoryRepository
                .findByMetadataIdAndVersion(metadataId, version)
                .orElseThrow(() -> new MetadataNotFoundException(metadataId, version));
        return metadataMapper.toHistoryResponse(history);
    }

    @Override
    @Transactional
    public void updateFreezeStatus(Long id, boolean freeze) {

        Metadata metadata = findActiveById(id);
        String currentUser = resolveCurrentUser();

        if (freeze) {
            metadata.freeze();
            logger.info("Metadata id={}, name={}, type={} frozen by user={}", id, metadata.getName(),
                metadata.getType(), currentUser);
        } else {
            metadata.unFreeze();
            logger.info("Metadata id={}, name={}, type={} unfrozen by user={}", id, metadata.getName(),
                metadata.getType(), currentUser);
        }

        metadataRepository.save(metadata);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByNameAndType(String name, MetadataType type) {

        return metadataRepository.existsByNameAndTypeAndDeletedFalse(name, type);
    }

    //  Private helpers
    /**
     * Load a non-deleted Metadata record or throw {@link MetadataNotFoundException}.
     */
    private Metadata findActiveById(Long id) {
        return metadataRepository.findByIdAndDeletedFalse(id)
            .orElseThrow(() -> new MetadataNotFoundException(id));
    }

    /**
     * Resolve the current user from RequestContext with a safe fallback to "system".
     */
    private String resolveCurrentUser() {
        String userName = TenantContext.getUsername();
        return (userName != null && !userName.isEmpty()) ? userName : "system";
    }

    /**
     * Copy the current state of {@code metadata} into a new {@link MetadataHistory} row.
     * Called before every update so the old version is never lost.
     */
    private void archiveCurrentVersion(Metadata metadata) {
        String currentUser = resolveCurrentUser();

        MetadataHistory historyEntry = MetadataHistory.builder()
            .metadata(metadata)
            .name(metadata.getName())
            .type(metadata.getType())
            .version(metadata.getVersion())
            .definition(metadata.getDefinition())
            .createdBy(metadata.getCreatedBy())
            .createdAt(metadata.getCreatedAt())
            .archivedBy(currentUser)
            .archivedAt(Instant.now())
            .build();

        metadataHistoryRepository.save(historyEntry);
        logger.info("Archived metadata id={} at version={}", metadata.getId(), metadata.getVersion());
    }

    /**
     * Convert a Spring Data {@link Page} into our generic {@link PagedResponse}.
     */
    private <T> PagedResponse<T> toPagedResponse(Page<T> page) {
        return new PagedResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages(),
            page.isLast()
        );
    }

    @Override
    public Metadata validateUpdateRequest(Long id, MetadataRequest request) {

        if (!metadataRepository.existsById(id)) throw new MetadataNotFoundException(id);

        Metadata existing = findActiveById(id);

        if (!existing.getName().equals(request.getName())) {

            logger.error("Metadata name mismatch old name: {}, new name: {}", existing.getName(), request.getName());
            throw new MetadataNameMismatchException(existing.getName(), request.getName());
        }

        if (existing.isFrozenByUserOrRecaster()) {

            logger.error("Metadata is frozen by '{}', cannot be updated", existing.getFrozenByLabel());
            throw new MetadataFrozenException(existing.getFrozenByLabel());
        }

        if (existing.getVersion() != request.getVersion()) {

            logger.error("Metadata version mismatch, current version: {} , requested version: {}", existing.getVersion(), request.getVersion());
            throw new MetadataVersionMismatchException(existing.getVersion(), request.getVersion());
        }

        return  existing;
    }

    private Map<String, Object> toMap(Metadata metadata) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", metadata.getId());
        map.put("name", metadata.getName());
        map.put("type", metadata.getType().name());
        map.put("definition", metadata.getDefinition());
        map.put("version", metadata.getVersion());
        map.put("cacheable", metadata.isCacheable());
        map.put("frozenByUser", metadata.isFrozenByUser());
        map.put("frozenByRecaster", metadata.isFrozenByRecaster());
        map.put("personallyIdentifiable", metadata.isPersonallyIdentifiable());
        map.put("ttlInMillies", metadata.getTtlInMillies());
        map.put("createdAt", metadata.getCreatedAt());
        map.put("createdBy", metadata.getCreatedBy());
        map.put("updatedAt", metadata.getUpdatedAt());
        map.put("updatedBy", metadata.getUpdatedBy());

        return map;
    }
}