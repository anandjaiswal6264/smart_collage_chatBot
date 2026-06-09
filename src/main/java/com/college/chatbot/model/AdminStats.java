package com.college.chatbot.model;

import java.util.Map;

/**
 * DTO for Admin Dashboard statistics
 */
public class AdminStats {
    private long totalChats;
    private long totalFAQs;
    private long activeCategories;
    private long unresolvedQueries;
    private double avgConfidence;
    private double avgRating;
    private Map<String, Long> categoryDistribution;
    private Map<String, Long> dailyChats;
    private java.util.List<FAQ> topFAQs;

    // Getters and Setters
    public long getTotalChats() { return totalChats; }
    public void setTotalChats(long totalChats) { this.totalChats = totalChats; }

    public long getTotalFAQs() { return totalFAQs; }
    public void setTotalFAQs(long totalFAQs) { this.totalFAQs = totalFAQs; }

    public long getActiveCategories() { return activeCategories; }
    public void setActiveCategories(long activeCategories) { this.activeCategories = activeCategories; }

    public long getUnresolvedQueries() { return unresolvedQueries; }
    public void setUnresolvedQueries(long unresolvedQueries) { this.unresolvedQueries = unresolvedQueries; }

    public double getAvgConfidence() { return avgConfidence; }
    public void setAvgConfidence(double avgConfidence) { this.avgConfidence = avgConfidence; }

    public double getAvgRating() { return avgRating; }
    public void setAvgRating(double avgRating) { this.avgRating = avgRating; }

    public Map<String, Long> getCategoryDistribution() { return categoryDistribution; }
    public void setCategoryDistribution(Map<String, Long> categoryDistribution) { this.categoryDistribution = categoryDistribution; }

    public Map<String, Long> getDailyChats() { return dailyChats; }
    public void setDailyChats(Map<String, Long> dailyChats) { this.dailyChats = dailyChats; }

    public java.util.List<FAQ> getTopFAQs() { return topFAQs; }
    public void setTopFAQs(java.util.List<FAQ> topFAQs) { this.topFAQs = topFAQs; }
}
