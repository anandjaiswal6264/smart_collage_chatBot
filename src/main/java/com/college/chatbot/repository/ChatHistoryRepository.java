package com.college.chatbot.repository;

import com.college.chatbot.model.ChatHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findBySessionIdOrderByTimestampAsc(String sessionId);

    List<ChatHistory> findByIsResolvedFalse();

    @Query("SELECT COUNT(c) FROM ChatHistory c WHERE c.isResolved = false")
    long countUnresolved();

    @Query("SELECT AVG(c.confidenceScore) FROM ChatHistory c WHERE c.confidenceScore IS NOT NULL")
    Double averageConfidence();

    @Query("SELECT AVG(c.userRating) FROM ChatHistory c WHERE c.userRating IS NOT NULL")
    Double averageRating();

    @Query("SELECT c.matchedCategory, COUNT(c) FROM ChatHistory c " +
           "WHERE c.matchedCategory IS NOT NULL GROUP BY c.matchedCategory ORDER BY COUNT(c) DESC")
    List<Object[]> getCategoryDistribution();

    @Query(value = "SELECT CAST(c.timestamp AS DATE) as chatDate, COUNT(c) FROM ChatHistory c " +
           "GROUP BY CAST(c.timestamp AS DATE) ORDER BY chatDate DESC")
    List<Object[]> getDailyChats();

    List<ChatHistory> findTop100ByOrderByTimestampDesc();
}
