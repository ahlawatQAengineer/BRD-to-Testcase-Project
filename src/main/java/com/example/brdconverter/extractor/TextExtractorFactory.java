package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.util.FileTypeDetector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.util.List;

/**
 * Factory class to provide appropriate text extractor based on file type.
 */
public class TextExtractorFactory {
    private static final Logger logger = LoggerFactory.getLogger(TextExtractorFactory.class);
    
    private static final List<TextExtractor> EXTRACTORS = List.of(
        new WordExtractor(),
        new ExcelExtractor(),
        new CsvExtractor(),
        new PdfExtractor()
    );
    
    /**
     * Gets the appropriate text extractor for the given file.
     * 
     * @param filePath the file to extract text from
     * @return the appropriate text extractor
     * @throws FileProcessingException if no suitable extractor is found
     */
    public static TextExtractor getExtractor(Path filePath) {
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        
        if (fileType == FileTypeDetector.FileType.UNKNOWN) {
            throw new FileProcessingException("Unsupported file type: " + filePath);
        }
        
        return EXTRACTORS.stream()
                .filter(extractor -> extractor.canHandle(filePath))
                .findFirst()
                .orElseThrow(() -> new FileProcessingException(
                    "No extractor found for file type: " + 
                    FileTypeDetector.getFileTypeDescription(fileType)));
    }
    
    /**
     * Checks if the file type is supported.
     * 
     * @param filePath the file to check
     * @return true if the file type is supported
     */
    public static boolean isSupportedFileType(Path filePath) {
        return FileTypeDetector.isSupportedFileType(filePath);
    }
} 