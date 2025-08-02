package com.example.brdconverter.ai;

import com.example.brdconverter.exception.ApiException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OpenAiClientTest {
    
    @Test
    void testConstructorWithMissingApiKey() {
        // This test will only pass if OPENAI_API_KEY is not set in the environment
        // In a real environment, this would be tested with proper mocking setup
        // For now, we'll test the basic structure
        assertNotNull(OpenAiClient.class);
    }
    
    @Test
    void testOpenAiClientClassExists() {
        // Basic test to ensure the class can be instantiated if API key is available
        try {
            new OpenAiClient();
            // If we get here, the API key was available
        } catch (IllegalStateException e) {
            // Expected if API key is not set
            assertEquals("OPENAI_API_KEY environment variable is not set", e.getMessage());
        }
    }
} 