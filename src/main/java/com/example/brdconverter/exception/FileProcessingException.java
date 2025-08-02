package com.example.brdconverter.exception;

/**
 * Exception thrown when there's an error processing BRD files.
 */
public class FileProcessingException extends BRDConverterException {
    
    public FileProcessingException(String message) {
        super(message);
    }
    
    public FileProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
} 