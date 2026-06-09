package com.college.chatbot.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for chatbot responses sent to the frontend
 */
public class ChatResponse {
    private String message;
    private String category;
    private double confidence;
    private List<String> suggestions;
    private LocalDateTime timestamp;
    private boolean resolved;

    public ChatResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ChatResponse(String message, String category, double confidence, List<String> suggestions) {
        this();
        this.message = message;
        this.category = category;
        this.confidence = confidence;
        this.suggestions = suggestions;
        this.resolved = true;
    }

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }

    public List<String> getSuggestions() { return suggestions; }
    public void setSuggestions(List<String> suggestions) { this.suggestions = suggestions; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }
}
