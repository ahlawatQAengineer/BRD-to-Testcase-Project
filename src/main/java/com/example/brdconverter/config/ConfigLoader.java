package com.example.brdconverter.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Loads configuration from properties file.
 */
public class ConfigLoader {
    private static final Logger logger = LoggerFactory.getLogger(ConfigLoader.class);
    private static final String CONFIG_FILE = "config.properties";
    
    private final Properties properties;
    
    public ConfigLoader() {
        this.properties = new Properties();
        loadProperties();
    }
    
    private void loadProperties() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("Could not find " + CONFIG_FILE);
            }
            properties.load(input);
            logger.info("Configuration loaded successfully");
        } catch (IOException e) {
            throw new RuntimeException("Error loading configuration", e);
        }
    }
    

    
    public String getOutputDirectory() {
        return properties.getProperty("app.output.directory", "output");
    }
    
    public String getInputDirectory() {
        return properties.getProperty("app.input.directory", "input");
    }
    
    public int getMaxChunkSize() {
        return Integer.parseInt(properties.getProperty("app.max.chunk.size", "4000"));
    }
    
    public int getRequestTimeoutSeconds() {
        return Integer.parseInt(properties.getProperty("app.request.timeout.seconds", "30"));
    }
    
    private String getRequiredProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Required property '" + key + "' is missing or empty");
        }
        return value.trim();
    }
    
    /**
     * Ensures the output directory exists.
     */
    public void ensureOutputDirectory() {
        try {
            Path outputPath = Path.of(getOutputDirectory());
            if (!Files.exists(outputPath)) {
                Files.createDirectories(outputPath);
                logger.info("Created output directory: {}", outputPath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to create output directory", e);
        }
    }
} 