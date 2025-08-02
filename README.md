# BRD-to-TestCase-Converter

A Java 21 application that converts Business Requirements Documents (BRD) into structured test cases using AI (Grok API). The application supports multiple input formats and generates Excel files with standardized test case templates.

## Features

- **Multi-format Support**: Handles DOC, DOCX, XLS, XLSX, CSV, and PDF files
- **AI-Powered Conversion**: Uses OpenAI GPT-3.5 API to intelligently convert BRD content to test cases
- **Structured Output**: Generates Excel files with 8 standardized columns
- **Modern Java**: Built with Java 21 using latest features (Records, var, Streams, Optional)
- **Robust Error Handling**: Comprehensive exception handling and logging
- **Modular Design**: Easy to extend and maintain

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- OpenAI API key (set as environment variable `OPENAI_API_KEY`)

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd BRD-to-TestCase-Converter
```

2. Configure the OpenAI API:
   - Set your OpenAI API key as an environment variable:
     ```bash
     # On Linux/Mac:
     export OPENAI_API_KEY=your_openai_api_key_here
     
     # On Windows:
     set OPENAI_API_KEY=your_openai_api_key_here
     ```

3. Build the project:
```bash
mvn clean package
```

## Usage

### Command Line

```bash
# Process all files in configured input directory
java -jar target/brdconverter-1.0.0.jar

# List supported files in input directory
java -jar target/brdconverter-1.0.0.jar --list

# Process a single file
java -jar target/brdconverter-1.0.0.jar <input_file_path>
```

### Examples

```bash
# Process all BRD files in the configured input directory
java -jar target/brdconverter-1.0.0.jar

# List what files will be processed
java -jar target/brdconverter-1.0.0.jar --list

# Convert a specific Word document
java -jar target/brdconverter-1.0.0.jar /path/to/requirements.docx

# Convert a specific Excel file
java -jar target/brdconverter-1.0.0.jar /path/to/requirements.xlsx

# Convert a specific PDF file
java -jar target/brdconverter-1.0.0.jar /path/to/requirements.pdf
```

### Output

The application generates an Excel file in the `output` directory with the following structure:

| Column | Description |
|--------|-------------|
| Test Case ID | Unique identifier for the test case |
| Test Scenario | Description of what is being tested |
| Preconditions | Requirements that must be met before testing |
| Test Steps | Step-by-step instructions for the test |
| Expected Result | Expected outcome of the test |
| Actual Result | Actual outcome (empty initially) |
| Status | Test execution status (Not Executed initially) |
| Remarks | Additional notes or comments |

## Project Structure

```
src/
├── main/java/com/example/brdconverter/
│   ├── App.java                    # Main application entry point
│   ├── config/
│   │   └── ConfigLoader.java       # Configuration management
│   ├── extractor/                  # Text extraction modules
│   │   ├── TextExtractor.java      # Interface for text extractors
│   │   ├── WordExtractor.java      # DOC/DOCX processing
│   │   ├── ExcelExtractor.java     # XLS/XLSX processing
│   │   ├── CsvExtractor.java       # CSV processing
│   │   ├── PdfExtractor.java       # PDF processing
│   │   └── TextExtractorFactory.java # Factory for extractors
 │   ├── ai/
 │   │   └── OpenAiClient.java       # OpenAI API integration
│   ├── model/
│   │   └── TestCase.java           # Test case data model
│   ├── writer/
│   │   └── ExcelWriter.java        # Excel file generation
│   ├── util/
│   │   └── FileTypeDetector.java   # File type detection
│   └── exception/                  # Custom exceptions
├── main/resources/
│   ├── config.properties           # Application configuration
│   └── logback.xml                 # Logging configuration
└── test/java/                      # Unit tests
```

## Configuration

### Configuration

#### Environment Variables
```bash
# Required: OpenAI API Key
export OPENAI_API_KEY=your_openai_api_key_here
```

#### Application Settings (config.properties)
```properties
# Input and Output Directories
app.input.directory=your input file location goes here
app.output.directory=your output file location goes here

# Processing Settings
app.max.chunk.size=4000
app.request.timeout.seconds=30
logging.level=INFO
```

**Note**: Update both `app.input.directory` and `app.output.directory` in `config.properties` to point to your desired locations.

## Development

### Running Tests

```bash
mvn test
```

### Building

```bash
mvn clean compile
```

### Creating Executable JAR

```bash
mvn clean package
```

The executable JAR will be created in the `target` directory.

## Dependencies

- **Apache POI**: Excel and Word document processing
- **OpenCSV**: CSV file handling
- **Apache PDFBox**: PDF text extraction
- **OkHttp**: HTTP client for API calls
- **Jackson**: JSON processing
- **SLF4J + Logback**: Logging framework
- **Google Guice**: Dependency injection
- **JUnit 5**: Unit testing

## Error Handling

The application includes comprehensive error handling:

- **FileProcessingException**: For file reading/writing errors
- **ApiException**: For API communication errors
- **BRDConverterException**: General application errors

All errors are logged with appropriate context and stack traces.

## Logging

The application uses SLF4J with Logback for logging:

- Console output for immediate feedback
- File logging in `logs/brdconverter.log`
- Configurable log levels in `logback.xml`

## Extensibility

The application is designed to be easily extensible:

- **New File Formats**: Implement the `TextExtractor` interface
- **Different AI Models**: Replace `GrokClient` with other AI service clients
- **Output Formats**: Extend `ExcelWriter` or create new writers

## Troubleshooting

### Common Issues

1. **API Key Error**: Ensure your OpenAI API key is correctly set as environment variable `OPENAI_API_KEY`
2. **File Not Found**: Verify the input file path is correct and the file exists
3. **Unsupported Format**: Check that the file extension is supported (.doc, .docx, .xls, .xlsx, .csv, .pdf)
4. **Network Issues**: Verify internet connectivity for API calls

### Debug Mode

Enable debug logging by setting `logging.level=DEBUG` in `config.properties` or by setting the environment variable.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## Support

For issues and questions, please create an issue in the project repository. 