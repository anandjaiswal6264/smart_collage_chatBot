package com.college.chatbot.service;

import com.college.chatbot.model.*;
import com.college.chatbot.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Admin Service - Handles admin dashboard operations
 */
@Service
public class AdminService {

    @Autowired
    private FAQRepository faqRepository;

    @Autowired
    private ChatHistoryRepository chatHistoryRepository;

    /**
     * Get dashboard statistics
     */
    public AdminStats getDashboardStats() {
        AdminStats stats = new AdminStats();

        stats.setTotalChats(chatHistoryRepository.count());
        stats.setTotalFAQs(faqRepository.count());
        stats.setActiveCategories(faqRepository.countActiveCategories());
        stats.setUnresolvedQueries(chatHistoryRepository.countUnresolved());

        Double avgConf = chatHistoryRepository.averageConfidence();
        stats.setAvgConfidence(avgConf != null ? Math.round(avgConf * 100.0) / 100.0 : 0.0);

        Double avgRating = chatHistoryRepository.averageRating();
        stats.setAvgRating(avgRating != null ? Math.round(avgRating * 10.0) / 10.0 : 0.0);

        // Category distribution
        Map<String, Long> categoryDist = new LinkedHashMap<>();
        List<Object[]> catResults = chatHistoryRepository.getCategoryDistribution();
        for (Object[] row : catResults) {
            categoryDist.put((String) row[0], (Long) row[1]);
        }
        stats.setCategoryDistribution(categoryDist);

        // Top FAQs
        List<FAQ> topFaqs = faqRepository.findTopFAQs().stream()
                .limit(10)
                .collect(Collectors.toList());
        stats.setTopFAQs(topFaqs);

        return stats;
    }

    /**
     * Get all FAQs
     */
    public List<FAQ> getAllFAQs() {
        return faqRepository.findAll();
    }

    /**
     * Get FAQ by ID
     */
    public Optional<FAQ> getFAQById(Long id) {
        return faqRepository.findById(id);
    }

    /**
     * Save or update FAQ
     */
    public FAQ saveFAQ(FAQ faq) {
        return faqRepository.save(faq);
    }

    /**
     * Delete FAQ
     */
    public void deleteFAQ(Long id) {
        faqRepository.deleteById(id);
    }

    /**
     * Get all chat history
     */
    public List<ChatHistory> getAllChatHistory() {
        return chatHistoryRepository.findTop100ByOrderByTimestampDesc();
    }

    /**
     * Get unresolved queries
     */
    public List<ChatHistory> getUnresolvedQueries() {
        return chatHistoryRepository.findByIsResolvedFalse();
    }

    /**
     * Get all categories
     */
    public List<String> getAllCategories() {
        return faqRepository.findAllActiveCategories();
    }
}
