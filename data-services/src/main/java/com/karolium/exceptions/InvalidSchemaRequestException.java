package com.karolium.exceptions;

/**
 * Thrown when an EntitySchemaRequest carries an invalid or incomplete
 * combination of fields for the declared changeType.
 *
 * Examples:
 *  - changeType=ALTER_TABLE but existingDefinition is null
 *  - changeType=CREATE_TABLE but incomingDefinition is null
 *  - changeType is an unrecognised value
 */
public class InvalidSchemaRequestException extends RuntimeException {

    public InvalidSchemaRequestException(String message) {
        super(message);
    }

    public InvalidSchemaRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}