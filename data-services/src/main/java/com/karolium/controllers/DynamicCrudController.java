package com.karolium.controllers;

import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karolium.dto.DynamicPagedResponse;
import com.karolium.services.DynamicCrudService;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

/**
 * Dynamic CRUD controller for runtime-defined entities.
 * All data is represented as Map<String, Object> — no compiled Java class needed.
 * Validation is performed against the stored JpaEntityMetadata definition.
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/i/generic/data")
public class DynamicCrudController {

    private final DynamicCrudService dynamicCrudService;

    /**
     * POST /i/dynamic/{entityName}
     * Create a new record for the given dynamic entity.
     */
    @PostMapping("/{entityName}")
    public ResponseEntity<Map<String, Object>> create(
        @PathVariable String entityName,
        @RequestBody @NotNull Map<String, Object> data) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(dynamicCrudService.create(entityName, data));
    }

    /**
     * GET /i/dynamic/{entityName}
     * List all records for the given dynamic entity (paginated).
     */
    @GetMapping("/{entityName}")
    public ResponseEntity<DynamicPagedResponse> getAll(
        @PathVariable String entityName,
        @RequestParam(defaultValue = "0")          int page,
        @RequestParam(defaultValue = "20")         int size,
        @RequestParam(defaultValue = "id")         String sortBy,
        @RequestParam(defaultValue = "DESC")       String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("ASC")
            ? Sort.by(sortBy).ascending()
            : Sort.by(sortBy).descending();

        return ResponseEntity.ok(
            dynamicCrudService.getAll(
                entityName,
                PageRequest.of(page, size, sort)
            )
        );
    }

    /**
     * GET /i/dynamic/{entityName}/{id}
     * Fetch a single record by ID.
     */
    @GetMapping("/{entityName}/{id}")
    public ResponseEntity<Map<String, Object>> findById(
        @PathVariable String entityName,
        @PathVariable Long id) {

        return ResponseEntity.ok(dynamicCrudService.findById(entityName, id));
    }

    /**
     * PUT /i/dynamic/{entityName}/{id}
     * Update an existing record.
     */
    @PutMapping("/{entityName}/{id}")
    public ResponseEntity<Map<String, Object>> update(
        @PathVariable String entityName,
        @PathVariable Long id,
        @RequestBody @NotNull Map<String, Object> data) {

        return ResponseEntity.ok(dynamicCrudService.update(entityName, id, data));
    }

    /**
     * DELETE /i/dynamic/{entityName}/{id}
     * Delete a record by ID.
     */
    @DeleteMapping("/{entityName}/{id}")
    public ResponseEntity<Void> delete(
        @PathVariable String entityName,
        @PathVariable Long id) {

        dynamicCrudService.delete(entityName, id);
        return ResponseEntity.noContent().build();
    }
}
