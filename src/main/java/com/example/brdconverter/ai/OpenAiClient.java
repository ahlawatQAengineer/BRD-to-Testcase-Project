package com.example.brdconverter.ai;

import com.example.brdconverter.exception.ApiException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Client for interacting with the OpenAI GPT-3.5 API.
 */
public class OpenAiClient {
    private static final Logger logger = LoggerFactory.getLogger(OpenAiClient.class);
    private static final String CONTENT_TYPE = "application/json";
    private static final String API_ENDPOINT = "https://api.openai.com/v1/chat/completions";
    private static final String MODEL = "gpt-3.5-turbo";
    private static final int TIMEOUT_SECONDS = 30;
    
    private final OkHttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String apiKey;
    
    public OpenAiClient() {
        this.apiKey = getApiKeyFromEnvironment();
        this.objectMapper = new ObjectMapper();
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .build();
    }
    
    /**
     * Gets the OpenAI API key from environment variable.
     * 
     * @return the API key
     * @throws IllegalStateException if the API key is not set
     */
    private String getApiKeyFromEnvironment() {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalStateException("OPENAI_API_KEY environment variable is not set");
        }
        return apiKey.trim();
    }
    
    /**
     * Sends a prompt to OpenAI GPT-3.5 and returns the response.
     * 
     * @param prompt the prompt to send
     * @return the AI response text
     * @throws ApiException if the API call fails
     */
    public String sendPrompt(String prompt) {
        logger.info("Sending prompt to OpenAI GPT-3.5 (prompt length: {} chars)", prompt.length());
        
        try {
            String requestBody = createRequestBody(prompt);
            Request request = createRequest(requestBody);
            
            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    String errorBody = response.body() != null ? response.body().string() : "No error body";
                    throw new ApiException("OpenAI API call failed with status: " + response.code() + 
                                         ", body: " + errorBody);
                }
                
                String responseBody = response.body().string();
                logger.debug("Received response from OpenAI API: {}", responseBody);
                
                return parseResponse(responseBody);
            }
        } catch (IOException e) {
            throw new ApiException("Failed to communicate with OpenAI API", e);
        }
    }
    
    /**
     * Creates the request body for the OpenAI API call.
     */
    private String createRequestBody(String prompt) throws IOException {
        var requestData = new Object() {
            public final String model = MODEL;
            public final Message[] messages = new Message[]{
                new Message("user", prompt)
            };
            public final int max_tokens = 4000;
            public final double temperature = 0.3;
        };
        
        return objectMapper.writeValueAsString(requestData);
    }
    
    /**
     * Creates the HTTP request for the OpenAI API.
     */
    private Request createRequest(String requestBody) {
        return new Request.Builder()
                .url(API_ENDPOINT)
                .addHeader("Authorization", "Bearer " + apiKey)
                .addHeader("Content-Type", CONTENT_TYPE)
                .post(RequestBody.create(requestBody, MediaType.get(CONTENT_TYPE)))
                .build();
    }
    
    /**
     * Parses the OpenAI API response and extracts the content.
     */
    private String parseResponse(String responseBody) throws IOException {
        JsonNode rootNode = objectMapper.readTree(responseBody);
        
        // Navigate to the content field in the response
        JsonNode choices = rootNode.get("choices");
        if (choices == null || choices.isEmpty()) {
            throw new ApiException("Invalid response format: no choices found");
        }
        
        JsonNode firstChoice = choices.get(0);
        JsonNode message = firstChoice.get("message");
        if (message == null) {
            throw new ApiException("Invalid response format: no message found");
        }
        
        String content = message.get("content").asText();
        logger.debug("Extracted content from OpenAI response: {}", content);
        
        return content;
    }
    
    /**
     * Message class for OpenAI API request.
     */
    private static class Message {
        public final String role;
        public final String content;
        
        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }
    }
} 