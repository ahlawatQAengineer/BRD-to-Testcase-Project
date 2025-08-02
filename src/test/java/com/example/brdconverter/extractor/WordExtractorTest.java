package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class WordExtractorTest {
    
    private WordExtractor wordExtractor;
    
    @BeforeEach
    void setUp() {
        wordExtractor = new WordExtractor();
    }
    
    @Test
    void testCanHandleDocFile() {
        Path docFile = Path.of("test.doc");
        assertTrue(wordExtractor.canHandle(docFile));
    }
    
    @Test
    void testCanHandleDocxFile() {
        Path docxFile = Path.of("test.docx");
        assertTrue(wordExtractor.canHandle(docxFile));
    }
    
    @Test
    void testCannotHandlePdfFile() {
        Path pdfFile = Path.of("test.pdf");
        assertFalse(wordExtractor.canHandle(pdfFile));
    }
    
    @Test
    void testCannotHandleNonExistentFile(@TempDir Path tempDir) {
        Path nonExistentFile = tempDir.resolve("nonexistent.doc");
        assertThrows(FileProcessingException.class, () -> {
            wordExtractor.extractText(nonExistentFile);
        });
    }
} 