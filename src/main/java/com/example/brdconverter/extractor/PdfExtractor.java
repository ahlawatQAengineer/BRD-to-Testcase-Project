package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.util.FileTypeDetector;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Extracts text from PDF files.
 */
public class PdfExtractor implements TextExtractor {
    private static final Logger logger = LoggerFactory.getLogger(PdfExtractor.class);
    
    @Override
    public String extractText(Path filePath) {
        logger.info("Extracting text from PDF file: {}", filePath);
        
        try (PDDocument document = PDDocument.load(filePath.toFile())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (IOException e) {
            throw new FileProcessingException("Failed to read PDF file: " + filePath, e);
        }
    }
    
    @Override
    public boolean canHandle(Path filePath) {
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        return fileType == FileTypeDetector.FileType.PDF;
    }
} 