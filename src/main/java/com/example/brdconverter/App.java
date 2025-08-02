package com.example.brdconverter;

import com.example.brdconverter.config.ConfigLoader;
import com.example.brdconverter.exception.BRDConverterException;
import com.example.brdconverter.extractor.TextExtractor;
import com.example.brdconverter.extractor.TextExtractorFactory;
import com.example.brdconverter.ai.OpenAiClient;
import com.example.brdconverter.model.TestCase;
import com.example.brdconverter.model.TestCaseJson;
import com.example.brdconverter.util.BatchProcessor;
import com.example.brdconverter.writer.ExcelWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main application class for BRD to Test Case conversion.
 */
public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);
    
    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                // No arguments - process all files from configured input directory
                processAllFiles();
            } else if (args.length == 1) {
                if ("--list".equals(args[0])) {
                    // List supported files in input directory
                    listSupportedFiles();
                } else {
                    // Process single file
                    String inputFilePath = args[0];
                    logger.info("Starting BRD to Test Case conversion for file: {}", inputFilePath);
                    
                    App app = new App();
                    app.convertBRDToTestCases(inputFilePath);
                    logger.info("BRD to Test Case conversion completed successfully");
                }
            } else {
                System.err.println("Usage:");
                System.err.println("  java -jar BRD-to-TestCase-Converter.jar                    # Process all files in input directory");
                System.err.println("  java -jar BRD-to-TestCase-Converter.jar --list            # List supported files in input directory");
                System.err.println("  java -jar BRD-to-TestCase-Converter.jar <input_file_path> # Process single file");
                System.exit(1);
            }
        } catch (Exception e) {
            logger.error("Failed to convert BRD to test cases", e);
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
    
    private static void processAllFiles() {
        logger.info("Starting batch processing of all BRD files in input directory");
        
        ConfigLoader config = new ConfigLoader();
        config.ensureOutputDirectory();
        
        BatchProcessor batchProcessor = new BatchProcessor(config);
        batchProcessor.processAllFiles();
        
        logger.info("Batch processing completed successfully");
    }
    
    private static void listSupportedFiles() {
        logger.info("Listing supported BRD files in input directory");
        
        ConfigLoader config = new ConfigLoader();
        BatchProcessor batchProcessor = new BatchProcessor(config);
        batchProcessor.listSupportedFiles();
    }
    
    /**
     * Converts a BRD file to test cases.
     * 
     * @param inputFilePath the path to the input BRD file
     * @throws BRDConverterException if conversion fails
     */
    public void convertBRDToTestCases(String inputFilePath) {
        Path inputPath = Path.of(inputFilePath);
        
        // Validate input file
        validateInputFile(inputPath);
        
        // Load configuration
        ConfigLoader config = new ConfigLoader();
        config.ensureOutputDirectory();
        
        // Extract text from BRD
        String brdContent = extractTextFromBRD(inputPath);
        logger.info("Extracted {} characters from BRD", brdContent.length());
        
        // Convert to test cases using Grok API
        List<TestCase> testCases = convertToTestCases(brdContent, config);
        logger.info("Generated {} test cases", testCases.size());
        
        // Write to Excel file
        writeTestCasesToExcel(testCases, config);
    }
    
    private void validateInputFile(Path inputPath) {
        if (!inputPath.toFile().exists()) {
            throw new BRDConverterException("Input file does not exist: " + inputPath);
        }
        
        if (!inputPath.toFile().isFile()) {
            throw new BRDConverterException("Input path is not a file: " + inputPath);
        }
        
        if (!TextExtractorFactory.isSupportedFileType(inputPath)) {
            throw new BRDConverterException("Unsupported file type: " + inputPath);
        }
    }
    
    private String extractTextFromBRD(Path inputPath) {
        logger.info("Extracting text from BRD file: {}", inputPath);
        
        TextExtractor extractor = TextExtractorFactory.getExtractor(inputPath);
        return extractor.extractText(inputPath);
    }
    
    private List<TestCase> convertToTestCases(String brdContent, ConfigLoader config) {
        logger.info("Converting BRD content to test cases using OpenAI GPT-3.5");
        
        OpenAiClient openAiClient = new OpenAiClient();
        String prompt = createPrompt(brdContent);
        String response = openAiClient.sendPrompt(prompt);
        
        return parseOpenAiResponse(response);
    }
    
    private String createPrompt(String brdContent) {
        return """
            Convert this BRD into test cases in the following format with 8 columns:
            [TestCaseID, TestScenario, Preconditions, TestSteps, ExpectedResult, ActualResult, Status, Remarks]
            Output only as JSON array of objects with these keys.
            
            BRD Content:
            """ + brdContent;
    }
    
    private List<TestCase> parseOpenAiResponse(String response) {
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            TestCaseJson[] testCaseJsons = mapper.readValue(response, TestCaseJson[].class);
            
            return java.util.Arrays.stream(testCaseJsons)
                    .map(TestCaseJson::toTestCase)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            logger.error("Failed to parse OpenAI response as JSON: {}", response, e);
            throw new BRDConverterException("Failed to parse OpenAI response", e);
        }
    }
    

    
    private void writeTestCasesToExcel(List<TestCase> testCases, ConfigLoader config) {
        logger.info("Writing test cases to Excel file");
        
        // Filter out null test cases
        List<TestCase> validTestCases = testCases.stream()
                .filter(tc -> tc != null)
                .collect(Collectors.toList());
        
        if (validTestCases.isEmpty()) {
            throw new BRDConverterException("No valid test cases generated");
        }
        
        String outputFilename = ExcelWriter.generateOutputFilename();
        Path outputPath = Path.of(config.getOutputDirectory(), outputFilename);
        
        ExcelWriter excelWriter = new ExcelWriter();
        excelWriter.writeTestCases(validTestCases, outputPath);
        
        logger.info("Test cases written to: {}", outputPath);
        System.out.println("Test cases generated successfully: " + outputPath);
    }
} 