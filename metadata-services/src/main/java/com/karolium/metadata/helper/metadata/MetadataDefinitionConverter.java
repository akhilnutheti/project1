package com.karolium.metadata.helper.metadata;

import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;

import lombok.RequiredArgsConstructor;

/**
 * Generic converter between any metadata domain object and the
 * {@code Map<String, Object>} definition stored by MetadataService.
 *
 * <p>Uses Jackson's {@link ObjectMapper#convertValue} — no manual field
 * mapping required. Works for any type as long as it is Jackson-compatible
 * (which all Lombok {@code @NoArgsConstructor} + {@code @Builder} classes are).
 */
@Component
@RequiredArgsConstructor
public class MetadataDefinitionConverter {


    private ObjectMapper objectMapper;


    /**
     * Converts any domain object → {@code Map<String, Object>}.
     *
     * @param domainObject the structured metadata domain object
     * @param <T>          the domain object type
     * @return a map representation suitable for storing as the metadata definition
     */
    public <T> Map<String, Object> toDefinitionMap(T domainObject) {
        return objectMapper.convertValue(domainObject, new TypeReference<>() {});
    }

    /**
     * Converts a raw {@code Map<String, Object>} back into a typed domain object.
     *
     * @param definition the raw map from the metadata definition field
     * @param type       the target class to deserialize into
     * @param <T>        the domain object type
     * @return a fully-populated domain object
     */
    public <T> T fromDefinitionMap(Map<String, Object> definition, Class<T> type) {
        return objectMapper.convertValue(definition, type);
    }
}