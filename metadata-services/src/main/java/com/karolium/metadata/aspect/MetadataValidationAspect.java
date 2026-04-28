package com.karolium.metadata.aspect;

import java.util.Arrays;

import jakarta.validation.Validator;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.karolium.metadata.annotation.MetadataDefinitionType;
import com.karolium.metadata.dto.request.MetadataRequest;
import com.karolium.metadata.enums.MetadataType;
import com.karolium.metadata.exception.InvalidMetadataDefinitionException;
import com.karolium.metadata.exception.InvalidMetadataTypeException;
import com.karolium.metadata.helper.metadata.MetadataDefinitionConverter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class MetadataValidationAspect {

    private final MetadataDefinitionConverter converter;
    private final Validator validator;

    @Before("""
        (@within(com.karolium.metadata.annotation.MetadataDefinitionType)
         && (
             @annotation(org.springframework.web.bind.annotation.PostMapping)
          || @annotation(org.springframework.web.bind.annotation.PutMapping)
         ))
        """)
    public void validateDefinition(JoinPoint joinPoint) {

        MetadataDefinitionType annotation = joinPoint
            .getTarget()
            .getClass()
            .getAnnotation(MetadataDefinitionType.class);

        if (annotation == null) return;

        // find MetadataRequest in args
        MetadataRequest request = Arrays.stream(joinPoint.getArgs())
            .filter(arg -> arg instanceof MetadataRequest)
            .map(arg -> (MetadataRequest) arg)
            .findFirst()
            .orElse(null);

        if (request == null) return;

        // ── 1. Validate type ───────────────────────────────────────────────────
        validateType(request.getType(), annotation.type());

        // ── 2. Validate definition ─────────────────────────────────────────────
        if (request.getDefinition() != null) {
            validateDefinition(request.getDefinition(), annotation.value());
        }
    }

    // ── Private helpers ────────────────────────────────────────────────────────

    private void validateType(MetadataType requestType, MetadataType expectedType) {

        if (requestType == null) {
            throw new InvalidMetadataTypeException(
                "type is required but was null — expected: " + expectedType.getDisplayName()
            );
        }

        if (requestType != expectedType) {
            throw new InvalidMetadataTypeException(
                "Invalid type [" + requestType.getDisplayName() + "] " +
                    "for this endpoint — expected: [" + expectedType.getDisplayName() + "]"
            );
        }

        log.debug("MetadataType validated — {}", requestType.getDisplayName());
    }

    private void validateDefinition(java.util.Map<String, Object> definition, Class<?> domainClass) {

        Object domainObject;
        try {
            domainObject = converter.fromDefinitionMap(definition, domainClass);
        } catch (Exception e) {
            throw new InvalidMetadataDefinitionException(domainClass.getSimpleName(),
                "definition cannot be deserialized into " + domainClass.getSimpleName()
            );
        }

        var violations = validator.validate(domainObject);
        if (!violations.isEmpty()) {
            throw new InvalidMetadataDefinitionException(domainClass.getSimpleName(), violations);
        }

        log.debug("definition validated as {}", domainClass.getSimpleName());
    }
}