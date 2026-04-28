package com.karolium.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.karolium.dto.EntitySchemaRequest;
import com.karolium.services.EntitySchemaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/i/generic/schema")
public class EntitySchemaController {

    private final EntitySchemaService entitySchemaService;

    @PostMapping("/load")
    public ResponseEntity<Void> loadEntity(
        @RequestBody @Valid EntitySchemaRequest request) {
        entitySchemaService.loadEntity(request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/reload/{tenantId}")
    public ResponseEntity<Void> reloadSessionFactory(
        @PathVariable String tenantId) {
        entitySchemaService.reloadSessionFactory(tenantId);
        return ResponseEntity.noContent().build();
    }
}