package com.example.brdconverter.exception;

/**
 * Main exception class for BRD converter application.
 */
public class BRDConverterException extends RuntimeException {
    
    public BRDConverterException(String message) {
        super(message);
    }
    
    public BRDConverterException(String message, Throwable cause) {
        super(message, cause);
    }
} 