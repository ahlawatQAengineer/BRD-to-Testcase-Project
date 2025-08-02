package com.example.brdconverter.util;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileTypeDetectorTest {
    
    @Test
    void testDetectWordDoc() {
        Path filePath = Path.of("document.doc");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.WORD_DOC, fileType);
    }
    
    @Test
    void testDetectWordDocx() {
        Path filePath = Path.of("document.docx");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.WORD_DOCX, fileType);
    }
    
    @Test
    void testDetectExcelXls() {
        Path filePath = Path.of("spreadsheet.xls");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.EXCEL_XLS, fileType);
    }
    
    @Test
    void testDetectExcelXlsx() {
        Path filePath = Path.of("spreadsheet.xlsx");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.EXCEL_XLSX, fileType);
    }
    
    @Test
    void testDetectCsv() {
        Path filePath = Path.of("data.csv");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.CSV, fileType);
    }
    
    @Test
    void testDetectPdf() {
        Path filePath = Path.of("document.pdf");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.PDF, fileType);
    }
    
    @Test
    void testDetectUnknownFile() {
        Path filePath = Path.of("document.txt");
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        assertEquals(FileTypeDetector.FileType.UNKNOWN, fileType);
    }
    
    @Test
    void testIsSupportedFileType() {
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.doc")));
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.docx")));
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.xls")));
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.xlsx")));
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.csv")));
        assertTrue(FileTypeDetector.isSupportedFileType(Path.of("test.pdf")));
        assertFalse(FileTypeDetector.isSupportedFileType(Path.of("test.txt")));
    }
    
    @Test
    void testGetFileTypeDescription() {
        assertEquals("Microsoft Word Document (.doc)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.WORD_DOC));
        assertEquals("Microsoft Word Document (.docx)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.WORD_DOCX));
        assertEquals("Microsoft Excel Spreadsheet (.xls)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.EXCEL_XLS));
        assertEquals("Microsoft Excel Spreadsheet (.xlsx)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.EXCEL_XLSX));
        assertEquals("Comma-Separated Values (.csv)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.CSV));
        assertEquals("Portable Document Format (.pdf)", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.PDF));
        assertEquals("Unknown/Unsupported file type", 
            FileTypeDetector.getFileTypeDescription(FileTypeDetector.FileType.UNKNOWN));
    }
} 