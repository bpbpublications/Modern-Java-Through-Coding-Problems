/**
 * Chapter 9: Web Scrapping & API Integration - AI
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Sentiment Analyzer using Open AI 
 */
package com.learning.java.chapter9.AIML;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SentimentAnalyzer {

    private static final String OPENAI_API_KEY = System.getenv("OPENAI_API_KEY");
    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";
    private static final String MODEL_NAME = "gpt-4o-mini";
    private final HttpClient   httpClient;
    private final ObjectMapper objectMapper;

    public SentimentAnalyzer() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .build();
        objectMapper = new ObjectMapper();
    }

    public String analyzeSentiment(String text) {
        try {
            // Prepare request body
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", MODEL_NAME);

            List<Map<String, String>> messages = new ArrayList<>();
            messages.add(Map.of("role", "system", "content", "You are a sentiment analysis assistant."));
            messages.add(Map.of("role", "user", "content", "Analyze sentiment: " + text));

            requestBody.put("messages", messages);

            String requestBodyJson = objectMapper.writeValueAsString(requestBody);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(OPENAI_API_URL))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + OPENAI_API_KEY)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBodyJson))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // Check HTTP status code
            int statusCode = response.statusCode();
            if (statusCode < 200 || statusCode >= 300) {
                return "API call failed with status code: " + statusCode + " and message: " + response.body();
            }
            
            // Parse response
            Map<String, Object> responseMap = objectMapper.readValue(
                    response.body(),
                    new TypeReference<Map<String, Object>>() {}
            );
            List<?> choices = (List<?>) responseMap.get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> firstChoice = (Map<String, Object>) choices.get(0);
                Map<String, Object> message = (Map<String, Object>) firstChoice.get("message");
                if (message != null) {
                    return message.getOrDefault("content", "").toString().trim();
                }
            }
            return "No sentiment detected.";

        } catch (java.net.http.HttpTimeoutException e) {
            return "API call timed out: " + e.getMessage();
        } catch (java.io.IOException e) {
            return "I/O error during API call: " + e.getMessage();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restore interrupt status
            return "API call interrupted: " + e.getMessage();
        } catch (Exception e) {
            return "Unexpected error analyzing sentiment: " + e.getMessage();
        }
    }
}
