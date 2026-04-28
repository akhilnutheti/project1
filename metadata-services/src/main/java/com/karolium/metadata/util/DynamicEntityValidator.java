package com.karolium.metadata.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.karolium.metadata.exception.DynamicEntityValidationException;
import com.karolium.metadata.model.entity.AttributeMetadata;
import com.karolium.metadata.model.entity.JpaEntityMetadata;
import com.karolium.metadata.logging.CustomLogger;

/**
 * Validates an incoming data map against the JpaEntityMetadata definition.
 *
 * Checks:
 * - No unknown fields
 * - Required (non-nullable) fields are present and non-null
 * - Field types are compatible with declared data type
 * - String max length respected
 * - Numeric precision respected
 * - Date/Time/Timestamp string formats are parseable
 * - UUID format is valid
 */
@Component
public class DynamicEntityValidator {

    private final CustomLogger logger =
        new CustomLogger(DynamicEntityValidator.class);

    /**
     * Validates the incoming data map against the entity metadata.
     * Throws DynamicEntityValidationException if any violations found.
     */
    public void validate(Map<String, Object> data, JpaEntityMetadata metadata) {

        List<String> violations = new ArrayList<>();

        // 1. Unknown fields
        for (String field : data.keySet()) {
            boolean known = metadata.getAttributes().stream()
                .anyMatch(a -> a.getName().equals(field)
                    || a.getColumnName().equals(field));
            if (!known) {
                violations.add("Unknown field: [" + field + "]");
            }
        }

        // 2. Validate each declared attribute
        for (AttributeMetadata attr : metadata.getAttributes()) {

            Object value = resolveValue(data, attr);

            // Required field missing
            if (!attr.isNullable()
                && value == null
                && (attr.getDefaultValue() == null
                || attr.getDefaultValue().toString().isBlank())) {
                violations.add("Field [" + attr.getName() + "] is required");
                continue;
            }

            // Skip further checks if null and nullable
            if (value == null) continue;

            // Type check
            String typeViolation = validateType(attr, value);
            if (typeViolation != null) {
                violations.add(typeViolation);
                continue; // skip further checks on this field if type is wrong
            }

            // String max length
            if (isStringType(attr) && value instanceof String s
                && attr.getMaxLength() != null && s.length() > attr.getMaxLength()) {
                violations.add("Field [" + attr.getName() + "] exceeds max length of "
                    + attr.getMaxLength() + " — actual length: " + s.length());
            }

            // Numeric precision
            if (isNumericType(attr) && value instanceof Number && attr.getPrecision() != null) {
                BigDecimal bd = new BigDecimal(value.toString());
                int scale           = attr.getScale() != null ? attr.getScale() : 0;
                int allowedIntDigits = attr.getPrecision() - scale;
                int actualIntDigits  = bd.precision() - bd.scale();
                if (actualIntDigits > allowedIntDigits) {
                    violations.add("Field [" + attr.getName()
                        + "] exceeds allowed precision of " + attr.getPrecision()
                        + " with scale " + scale);
                }
            }
        }

        if (!violations.isEmpty()) {
            logger.debug("Validation failed for entity: {} — {} violation(s)",
                metadata.getName(), violations.size());
            throw new DynamicEntityValidationException(metadata.getName(), violations);
        }

        logger.debug("Validation passed for entity: {}", metadata.getName());
    }

    // ── Private helpers ────────────────────────────────────────────────────────

    /**
     * Resolves the value from the map using either the attribute name or column name.
     * Accepts both so callers can send either camelCase or snake_case keys.
     */
    private Object resolveValue(Map<String, Object> data, AttributeMetadata attr) {
        if (data.containsKey(attr.getName()))       return data.get(attr.getName());
        if (data.containsKey(attr.getColumnName())) return data.get(attr.getColumnName());
        return null;
    }

    /**
     * Validates the value type against the declared data type.
     * Returns a violation message string if invalid, null if valid.
     */
    private String validateType(AttributeMetadata attr, Object value) {

        return switch (attr.getDataType().toUpperCase()) {

            case "STRING", "VARCHAR", "TEXT" -> {
                if (!(value instanceof String)) {
                    yield "Field [" + attr.getName() + "] must be a String";
                }
                yield null;
            }

            case "INTEGER", "INT" -> {
                if (!(value instanceof Integer) && !(value instanceof Long)) {
                    yield "Field [" + attr.getName() + "] must be an Integer";
                }
                yield null;
            }

            case "LONG", "BIGINT" -> {
                if (!(value instanceof Long) && !(value instanceof Integer)) {
                    yield "Field [" + attr.getName() + "] must be a Long";
                }
                yield null;
            }

            case "BOOLEAN", "BOOL" -> {
                if (!(value instanceof Boolean)) {
                    yield "Field [" + attr.getName() + "] must be a Boolean (true/false)";
                }
                yield null;
            }

            case "DOUBLE", "FLOAT" -> {
                if (!(value instanceof Double) && !(value instanceof Float)
                    && !(value instanceof Integer) && !(value instanceof Long)) {
                    yield "Field [" + attr.getName() + "] must be a Number";
                }
                yield null;
            }

            // JSON gives Double or Integer for NUMERIC — both accepted, coerced to BigDecimal later
            case "NUMERIC", "DECIMAL", "BIGDECIMAL" -> {
                if (!(value instanceof Number)) {
                    yield "Field [" + attr.getName() + "] must be a Number";
                }
                yield null;
            }

            // Date/Time types — must be String in ISO format, validated by attempting parse
            case "DATE" -> {
                if (!(value instanceof String)) {
                    yield "Field [" + attr.getName()
                        + "] must be a String in ISO date format (e.g. 2026-01-15)";
                }
                try {
                    LocalDate.parse(value.toString());
                    yield null;
                } catch (DateTimeParseException e) {
                    yield "Field [" + attr.getName()
                        + "] has invalid date format — expected ISO date (e.g. 2026-01-15),"
                        + " got: [" + value + "]";
                }
            }

            case "TIME" -> {
                if (!(value instanceof String)) {
                    yield "Field [" + attr.getName()
                        + "] must be a String in ISO time format (e.g. 14:30:00)";
                }
                try {
                    LocalTime.parse(value.toString());
                    yield null;
                } catch (DateTimeParseException e) {
                    yield "Field [" + attr.getName()
                        + "] has invalid time format — expected ISO time (e.g. 14:30:00),"
                        + " got: [" + value + "]";
                }
            }

            case "TIMESTAMP", "INSTANT", "LOCALDATETIME" -> {
                if (!(value instanceof String)) {
                    yield "Field [" + attr.getName()
                        + "] must be a String in ISO datetime format"
                        + " (e.g. 2026-01-15T10:00:00Z)";
                }
                try {
                    java.time.Instant.parse(value.toString());
                    yield null;
                } catch (DateTimeParseException e) {
                    yield "Field [" + attr.getName()
                        + "] has invalid datetime format — expected ISO instant"
                        + " (e.g. 2026-01-15T10:00:00Z), got: [" + value + "]";
                }
            }

            case "UUID" -> {
                if (!(value instanceof String)) {
                    yield "Field [" + attr.getName() + "] must be a UUID String";
                }
                try {
                    UUID.fromString(value.toString());
                    yield null;
                } catch (IllegalArgumentException e) {
                    yield "Field [" + attr.getName()
                        + "] has invalid UUID format, got: [" + value + "]";
                }
            }

            case "BLOB", "BYTEA" -> {
                if (!(value instanceof String) && !(value instanceof byte[])) {
                    yield "Field [" + attr.getName()
                        + "] must be a Base64 encoded String or byte array";
                }
                yield null;
            }

            // Unknown type — pass through, coercion will handle or Hibernate will reject
            default -> null;
        };
    }

    private boolean isStringType(AttributeMetadata attr) {
        return switch (attr.getDataType().toUpperCase()) {
            case "STRING", "VARCHAR", "TEXT" -> true;
            default                          -> false;
        };
    }

    private boolean isNumericType(AttributeMetadata attr) {
        return switch (attr.getDataType().toUpperCase()) {
            case "NUMERIC", "DECIMAL", "BIGDECIMAL",
                 "DOUBLE", "FLOAT"           -> true;
            default                          -> false;
        };
    }
}