package com.college.chatbot.controller;

import com.college.chatbot.model.*;
import com.college.chatbot.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Admin Controller - Handles admin dashboard and FAQ management
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * Admin dashboard page
     */
    @GetMapping
    public String dashboard(Model model) {
        AdminStats stats = adminService.getDashboardStats();
        model.addAttribute("stats", stats);
        return "admin";
    }

    /**
     * FAQ Management page
     */
    @GetMapping("/faqs")
    public String faqManagement(Model model) {
        model.addAttribute("faqs", adminService.getAllFAQs());
        model.addAttribute("categories", adminService.getAllCategories());
        return "admin-faqs";
    }

    /**
     * Chat history page
     */
    @GetMapping("/history")
    public String chatHistory(Model model) {
        model.addAttribute("history", adminService.getAllChatHistory());
        return "admin-history";
    }

    // ===================== REST API Endpoints =====================

    /**
     * API: Get dashboard stats
     */
    @GetMapping("/api/stats")
    @ResponseBody
    public ResponseEntity<AdminStats> getStats() {
        return ResponseEntity.ok(adminService.getDashboardStats());
    }

    /**
     * API: Get all FAQs
     */
    @GetMapping("/api/faqs")
    @ResponseBody
    public ResponseEntity<List<FAQ>> getAllFAQs() {
        return ResponseEntity.ok(adminService.getAllFAQs());
    }

    /**
     * API: Create new FAQ
     */
    @PostMapping("/api/faqs")
    @ResponseBody
    public ResponseEntity<FAQ> createFAQ(@RequestBody FAQ faq) {
        return ResponseEntity.ok(adminService.saveFAQ(faq));
    }

    /**
     * API: Update FAQ
     */
    @PutMapping("/api/faqs/{id}")
    @ResponseBody
    public ResponseEntity<FAQ> updateFAQ(@PathVariable Long id, @RequestBody FAQ faq) {
        return adminService.getFAQById(id).map(existing -> {
            existing.setCategory(faq.getCategory());
            existing.setQuestion(faq.getQuestion());
            existing.setAnswer(faq.getAnswer());
            existing.setKeywords(faq.getKeywords());
            existing.setPriorityScore(faq.getPriorityScore());
            existing.setIsActive(faq.getIsActive());
            return ResponseEntity.ok(adminService.saveFAQ(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * API: Delete FAQ
     */
    @DeleteMapping("/api/faqs/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, String>> deleteFAQ(@PathVariable Long id) {
        adminService.deleteFAQ(id);
        return ResponseEntity.ok(Map.of("status", "deleted"));
    }

    /**
     * API: Get chat history
     */
    @GetMapping("/api/history")
    @ResponseBody
    public ResponseEntity<List<ChatHistory>> getChatHistory() {
        return ResponseEntity.ok(adminService.getAllChatHistory());
    }

    /**
     * API: Get unresolved queries
     */
    @GetMapping("/api/unresolved")
    @ResponseBody
    public ResponseEntity<List<ChatHistory>> getUnresolved() {
        return ResponseEntity.ok(adminService.getUnresolvedQueries());
    }
}
