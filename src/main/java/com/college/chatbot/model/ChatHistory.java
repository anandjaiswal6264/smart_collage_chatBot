package com.college.chatbot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * ChatHistory Entity - Stores all chat conversations
 */
@Entity
@Table(name = "chat_history")
public class ChatHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false)
    private String sessionId;

    @Column(name = "user_message", nullable = false, length = 1000)
    private String userMessage;

    @Column(name = "bot_response", nullable = false, length = 2000)
    private String botResponse;

    @Column(name = "matched_category")
    private String matchedCategory;

    @Column(name = "confidence_score")
    private Double confidenceScore;

    @Column(name = "is_resolved")
    private Boolean isResolved = true;

    @Column(name = "user_rating")
    private Integer userRating; // 1-5 star rating

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Column(name = "ip_address")
    private String ipAddress;

    // Constructors
    public ChatHistory() {
        this.timestamp = LocalDateTime.now();
    }

    public ChatHistory(String sessionId, String userMessage, String botResponse, 
                       String matchedCategory, Double confidenceScore) {
        this();
        this.sessionId = sessionId;
        this.userMessage = userMessage;
        this.botResponse = botResponse;
        this.matchedCategory = matchedCategory;
        this.confidenceScore = confidenceScore;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public String getUserMessage() { return userMessage; }
    public void setUserMessage(String userMessage) { this.userMessage = userMessage; }

    public String getBotResponse() { return botResponse; }
    public void setBotResponse(String botResponse) { this.botResponse = botResponse; }

    public String getMatchedCategory() { return matchedCategory; }
    public void setMatchedCategory(String matchedCategory) { this.matchedCategory = matchedCategory; }

    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

    public Boolean getIsResolved() { return isResolved; }
    public void setIsResolved(Boolean isResolved) { this.isResolved = isResolved; }

    public Integer getUserRating() { return userRating; }
    public void setUserRating(Integer userRating) { this.userRating = userRating; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}
