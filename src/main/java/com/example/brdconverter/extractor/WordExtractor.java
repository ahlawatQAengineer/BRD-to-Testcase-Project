package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.util.FileTypeDetector;
import org.apache.poi.hwpf.HWPFDocument;

import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Extracts text from Microsoft Word documents (.doc and .docx).
 */
public class WordExtractor implements TextExtractor {
    private static final Logger logger = LoggerFactory.getLogger(WordExtractor.class);
    
    @Override
    public String extractText(Path filePath) {
        logger.info("Extracting text from Word document: {}", filePath);
        
        try (InputStream inputStream = Files.newInputStream(filePath)) {
            FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
            
            return switch (fileType) {
                case WORD_DOC -> extractFromDoc(inputStream);
                case WORD_DOCX -> extractFromDocx(inputStream);
                default -> throw new FileProcessingException("Unsupported Word file format: " + filePath);
            };
        } catch (IOException e) {
            throw new FileProcessingException("Failed to read Word document: " + filePath, e);
        }
    }
    
    private String extractFromDoc(InputStream inputStream) throws IOException {
        try (HWPFDocument document = new HWPFDocument(inputStream)) {
            var extractor = new org.apache.poi.hwpf.extractor.WordExtractor(document);
            return extractor.getText();
        }
    }
    
    private String extractFromDocx(InputStream inputStream) throws IOException {
        try (XWPFDocument document = new XWPFDocument(inputStream)) {
            XWPFWordExtractor extractor = new XWPFWordExtractor(document);
            return extractor.getText();
        }
    }
    
    @Override
    public boolean canHandle(Path filePath) {
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        return fileType == FileTypeDetector.FileType.WORD_DOC || 
               fileType == FileTypeDetector.FileType.WORD_DOCX;
    }
} 