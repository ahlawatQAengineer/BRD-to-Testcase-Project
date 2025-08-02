package com.example.brdconverter.extractor;

import java.nio.file.Path;

/**
 * Interface for extracting text from different file formats.
 */
public interface TextExtractor {
    
    /**
     * Extracts text content from the specified file.
     * 
     * @param filePath the path to the file to extract text from
     * @return the extracted text content
     * @throws com.example.brdconverter.exception.FileProcessingException if extraction fails
     */
    String extractText(Path filePath);
    
    /**
     * Checks if this extractor can handle the given file type.
     * 
     * @param filePath the file to check
     * @return true if this extractor can handle the file
     */
    boolean canHandle(Path filePath);
} 