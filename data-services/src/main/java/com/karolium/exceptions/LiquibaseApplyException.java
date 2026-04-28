package com.karolium.exceptions;

/**
 * Thrown when applying a Liquibase changeset to the tenant's database fails.
 */
public class LiquibaseApplyException extends RuntimeException {

    public LiquibaseApplyException(String changesetId, String tenantId, Throwable cause) {
        super("Failed to apply Liquibase changeset [" + changesetId
            + "] on tenant [" + tenantId + "]", cause);
    }
}