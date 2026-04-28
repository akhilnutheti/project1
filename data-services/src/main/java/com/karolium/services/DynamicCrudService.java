package com.karolium.services;

import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.karolium.dto.DynamicPagedResponse;

public interface DynamicCrudService {

    Map<String, Object> create(String entityName, Map<String, Object> data);

    DynamicPagedResponse getAll(String entityName, Pageable pageable);

    Map<String, Object> findById(String entityName, Long id);

    Map<String, Object> update(String entityName, Long id, Map<String, Object> data);

    void delete(String entityName, Long id);
}