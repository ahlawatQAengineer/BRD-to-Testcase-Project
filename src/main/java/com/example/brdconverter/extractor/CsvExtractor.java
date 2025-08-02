package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.util.FileTypeDetector;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Extracts text from CSV files.
 */
public class CsvExtractor implements TextExtractor {
    private static final Logger logger = LoggerFactory.getLogger(CsvExtractor.class);
    
    @Override
    public String extractText(Path filePath) {
        logger.info("Extracting text from CSV file: {}", filePath);
        
        try (Reader reader = Files.newBufferedReader(filePath);
             CSVReader csvReader = new CSVReader(reader)) {
            
            StringBuilder content = new StringBuilder();
            var rows = csvReader.readAll();
            
            for (String[] row : rows) {
                String rowText = Arrays.stream(row)
                        .map(String::trim)
                        .filter(cell -> !cell.isEmpty())
                        .collect(Collectors.joining(" | "));
                
                if (!rowText.isEmpty()) {
                    content.append(rowText).append("\n");
                }
            }
            
            return content.toString().trim();
        } catch (IOException e) {
            throw new FileProcessingException("Failed to read CSV file: " + filePath, e);
        } catch (CsvException e) {
            throw new FileProcessingException("Failed to parse CSV file: " + filePath, e);
        }
    }
    
    @Override
    public boolean canHandle(Path filePath) {
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        return fileType == FileTypeDetector.FileType.CSV;
    }
} 