package com.karolium.exceptions;

import java.util.List;

public class DynamicEntityValidationException extends RuntimeException {

    private final List<String> violations;

    public DynamicEntityValidationException(String entityName, List<String> violations) {
        super("Validation failed for entity [" + entityName + "]: "
            + String.join(", ", violations));
        this.violations = violations;
    }

    public List<String> getViolations() {
        return violations;
    }
}
