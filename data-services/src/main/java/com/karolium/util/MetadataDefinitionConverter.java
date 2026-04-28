package com.karolium.util;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;



import lombok.RequiredArgsConstructor;

/**
 * Generic converter between any metadata domain object and the
 * {@code Map<String, Object>} definition stored by MetadataService.
 */
@Component
@RequiredArgsConstructor
public class MetadataDefinitionConverter {

    private final ObjectMapper objectMapper;

    /**
     * Converts any domain object → {@code Map<String, Object>}.
     */
    public <T> Map<String, Object> toDefinitionMap(T domainObject) {
        return objectMapper.convertValue(domainObject, new TypeReference<>() {});
    }

    /**
     * Converts a raw {@code Map<String, Object>} back into a typed domain object.
     */
    public <T> T fromDefinitionMap(Map<String, Object> definition, Class<T> type) {
        return objectMapper.convertValue(definition, type);
    }
}