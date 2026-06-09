package com.college.chatbot.repository;

import com.college.chatbot.model.FAQ;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FAQRepository extends JpaRepository<FAQ, Long> {

    List<FAQ> findByIsActiveTrue();

    List<FAQ> findByCategoryAndIsActiveTrue(String category);

    @Query("SELECT DISTINCT f.category FROM FAQ f WHERE f.isActive = true")
    List<String> findAllActiveCategories();

    @Query("SELECT f FROM FAQ f WHERE f.isActive = true ORDER BY f.hitCount DESC")
    List<FAQ> findTopFAQs();

    @Query("SELECT f FROM FAQ f WHERE f.isActive = true AND " +
           "(LOWER(f.question) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(f.keywords) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<FAQ> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT COUNT(DISTINCT f.category) FROM FAQ f WHERE f.isActive = true")
    long countActiveCategories();

    List<FAQ> findByCategory(String category);
}
