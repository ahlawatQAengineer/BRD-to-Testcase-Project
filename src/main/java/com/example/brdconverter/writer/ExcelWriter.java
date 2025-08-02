package com.example.brdconverter.writer;

import com.example.brdconverter.exception.FileProcessingException;
import com.example.brdconverter.model.TestCase;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Writes test cases to Excel files.
 */
public class ExcelWriter {
    private static final Logger logger = LoggerFactory.getLogger(ExcelWriter.class);
    private static final String[] HEADERS = {
        "Test Case ID", "Test Scenario", "Preconditions", "Test Steps", 
        "Expected Result", "Actual Result", "Status", "Remarks"
    };
    
    /**
     * Writes test cases to an Excel file.
     * 
     * @param testCases the list of test cases to write
     * @param outputPath the path where the Excel file should be saved
     * @throws FileProcessingException if writing fails
     */
    public void writeTestCases(List<TestCase> testCases, Path outputPath) {
        logger.info("Writing {} test cases to Excel file: {}", testCases.size(), outputPath);
        
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Test Cases");
            
            // Create header style
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            // Write headers
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < HEADERS.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(HEADERS[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Write test cases
            for (int i = 0; i < testCases.size(); i++) {
                Row row = sheet.createRow(i + 1);
                TestCase testCase = testCases.get(i);
                String[] values = testCase.toArray();
                
                for (int j = 0; j < values.length; j++) {
                    Cell cell = row.createCell(j);
                    cell.setCellValue(values[j]);
                }
            }
            
            // Auto-size columns
            for (int i = 0; i < HEADERS.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream(outputPath.toFile())) {
                workbook.write(fileOut);
            }
            
            logger.info("Successfully wrote test cases to Excel file: {}", outputPath);
        } catch (IOException e) {
            throw new FileProcessingException("Failed to write Excel file: " + outputPath, e);
        }
    }
    
    /**
     * Creates a header style for the Excel sheet.
     */
    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        return style;
    }
    
    /**
     * Generates a timestamped filename for the output Excel file.
     */
    public static String generateOutputFilename() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        return "testcases_" + timestamp + ".xlsx";
    }
} 