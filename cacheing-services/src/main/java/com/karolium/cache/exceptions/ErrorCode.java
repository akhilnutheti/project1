package com.karolium.cache.exceptions;

/**
 * Interface for ErrorCode
 * Includes Error Code that acts Message Key 
 * and Default Message
 * 
 * @author Prasanna
 */
public interface ErrorCode {
    
    /**
     * Method that returns the Error Code
     * Acts as Message Key
     * 
     * @return String Error Code that acts Message Key
     */
    String getErrorCode();
    
    /**
     * Method that returns the Default Message
     * 
     * @return String Default Message for the Error Code
     */
    String getDefaultMessage();
    
}