package com.example.brdconverter.util;

import com.example.brdconverter.App;
import com.example.brdconverter.config.ConfigLoader;
import com.example.brdconverter.exception.BRDConverterException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for batch processing BRD files from a configured input directory.
 */
public class BatchProcessor {
    private static final Logger logger = LoggerFactory.getLogger(BatchProcessor.class);
    
    private final ConfigLoader config;
    private final App app;
    
    public BatchProcessor(ConfigLoader config) {
        this.config = config;
        this.app = new App();
    }
    
    /**
     * Processes all supported BRD files in the configured input directory.
     */
    public void processAllFiles() {
        Path inputDir = Path.of(config.getInputDirectory());
        
        if (!Files.exists(inputDir)) {
            throw new BRDConverterException("Input directory does not exist: " + inputDir);
        }
        
        if (!Files.isDirectory(inputDir)) {
            throw new BRDConverterException("Input path is not a directory: " + inputDir);
        }
        
        List<Path> supportedFiles = findSupportedFiles(inputDir);
        
        if (supportedFiles.isEmpty()) {
            logger.info("No supported BRD files found in input directory: {}", inputDir);
            return;
        }
        
        logger.info("Found {} supported BRD files to process", supportedFiles.size());
        
        for (Path file : supportedFiles) {
            try {
                logger.info("Processing file: {}", file.getFileName());
                app.convertBRDToTestCases(file.toString());
                logger.info("Successfully processed: {}", file.getFileName());
            } catch (Exception e) {
                logger.error("Failed to process file: {}", file.getFileName(), e);
                System.err.println("Error processing " + file.getFileName() + ": " + e.getMessage());
            }
        }
        
        logger.info("Batch processing completed. Processed {} files", supportedFiles.size());
    }
    
    /**
     * Finds all supported BRD files in the given directory.
     */
    private List<Path> findSupportedFiles(Path directory) {
        try {
            return Files.list(directory)
                    .filter(Files::isRegularFile)
                    .filter(FileTypeDetector::isSupportedFileType)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new BRDConverterException("Failed to read input directory: " + directory, e);
        }
    }
    
    /**
     * Lists all supported files in the input directory without processing them.
     */
    public void listSupportedFiles() {
        Path inputDir = Path.of(config.getInputDirectory());
        
        if (!Files.exists(inputDir)) {
            System.out.println("Input directory does not exist: " + inputDir);
            return;
        }
        
        List<Path> supportedFiles = findSupportedFiles(inputDir);
        
        if (supportedFiles.isEmpty()) {
            System.out.println("No supported BRD files found in: " + inputDir);
            return;
        }
        
        System.out.println("Supported BRD files found in " + inputDir + ":");
        for (Path file : supportedFiles) {
            FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(file);
            System.out.println("  - " + file.getFileName() + " (" + 
                             FileTypeDetector.getFileTypeDescription(fileType) + ")");
        }
    }
} 