package com.example.brdconverter.extractor;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.util.FileTypeDetector;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

/**
 * Extracts text from Microsoft Excel spreadsheets (.xls and .xlsx).
 */
public class ExcelExtractor implements TextExtractor {
    private static final Logger logger = LoggerFactory.getLogger(ExcelExtractor.class);
    
    @Override
    public String extractText(Path filePath) {
        logger.info("Extracting text from Excel spreadsheet: {}", filePath);
        
        try (InputStream inputStream = Files.newInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(inputStream)) {
            
            StringBuilder content = new StringBuilder();
            
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                content.append("Sheet: ").append(sheet.getSheetName()).append("\n");
                
                for (Row row : sheet) {
                    String rowText = extractRowText(row);
                    if (!rowText.trim().isEmpty()) {
                        content.append(rowText).append("\n");
                    }
                }
                content.append("\n");
            }
            
            return content.toString().trim();
        } catch (IOException e) {
            throw new FileProcessingException("Failed to read Excel spreadsheet: " + filePath, e);
        }
    }
    
    private String extractRowText(Row row) {
        if (row == null) return "";
        
        StringBuilder rowText = new StringBuilder();
        for (int i = 0; i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            String cellValue = getCellValue(cell);
            if (!cellValue.trim().isEmpty()) {
                if (rowText.length() > 0) {
                    rowText.append(" | ");
                }
                rowText.append(cellValue);
            }
        }
        return rowText.toString();
    }
    
    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield cell.getDateCellValue().toString();
                } else {
                    yield String.valueOf(cell.getNumericCellValue());
                }
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            case BLANK -> "";
            default -> "";
        };
    }
    
    @Override
    public boolean canHandle(Path filePath) {
        FileTypeDetector.FileType fileType = FileTypeDetector.detectFileType(filePath);
        return fileType == FileTypeDetector.FileType.EXCEL_XLS || 
               fileType == FileTypeDetector.FileType.EXCEL_XLSX;
    }
} 