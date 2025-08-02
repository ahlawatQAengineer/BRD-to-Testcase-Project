package com.example.brdconverter.util;

import java.nio.file.Path;

/**
 * Utility class to detect file types based on file extensions.
 */
public class FileTypeDetector {
    
    public enum FileType {
        WORD_DOC(".doc"),
        WORD_DOCX(".docx"),
        EXCEL_XLS(".xls"),
        EXCEL_XLSX(".xlsx"),
        CSV(".csv"),
        PDF(".pdf"),
        UNKNOWN("unknown");
        
        private final String extension;
        
        FileType(String extension) {
            this.extension = extension;
        }
        
        public String getExtension() {
            return extension;
        }
    }
    
    /**
     * Detects the file type based on the file extension.
     */
    public static FileType detectFileType(Path filePath) {
        String fileName = filePath.toString().toLowerCase();
        
        for (FileType fileType : FileType.values()) {
            if (fileType == FileType.UNKNOWN) continue;
            
            if (fileName.endsWith(fileType.getExtension())) {
                return fileType;
            }
        }
        
        return FileType.UNKNOWN;
    }
    
    /**
     * Checks if the file type is supported.
     */
    public static boolean isSupportedFileType(Path filePath) {
        FileType fileType = detectFileType(filePath);
        return fileType != FileType.UNKNOWN;
    }
    
    /**
     * Gets a human-readable description of the file type.
     */
    public static String getFileTypeDescription(FileType fileType) {
        return switch (fileType) {
            case WORD_DOC -> "Microsoft Word Document (.doc)";
            case WORD_DOCX -> "Microsoft Word Document (.docx)";
            case EXCEL_XLS -> "Microsoft Excel Spreadsheet (.xls)";
            case EXCEL_XLSX -> "Microsoft Excel Spreadsheet (.xlsx)";
            case CSV -> "Comma-Separated Values (.csv)";
            case PDF -> "Portable Document Format (.pdf)";
            case UNKNOWN -> "Unknown/Unsupported file type";
        };
    }
} 