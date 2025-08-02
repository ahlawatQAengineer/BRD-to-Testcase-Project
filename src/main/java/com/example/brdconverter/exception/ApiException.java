package com.example.brdconverter.exception;

/**
 * Exception thrown when there's an error with API calls.
 */
public class ApiException extends BRDConverterException {
    
    public ApiException(String message) {
        super(message);
    }
    
    public ApiException(String message, Throwable cause) {
        super(message, cause);
    }
} 