package com.college.chatbot.controller;

import com.college.chatbot.model.*;
import com.college.chatbot.service.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Chat Controller - Handles chat page and API endpoints
 */
@Controller
public class ChatController {

    @Autowired
    private ChatbotService chatbotService;

    /**
     * Main chat page
     */
    @GetMapping("/")
    public String chatPage(Model model) {
        List<String> categories = chatbotService.getAllCategories();
        model.addAttribute("categories", categories);
        return "chat";
    }

    /**
     * FAQ page
     */
    @GetMapping("/faq")
    public String faqPage(Model model) {
        List<String> categories = chatbotService.getAllCategories();
        model.addAttribute("categories", categories);

        // Get FAQs grouped by category
        java.util.Map<String, List<FAQ>> faqsByCategory = new java.util.LinkedHashMap<>();
        for (String cat : categories) {
            faqsByCategory.put(cat, chatbotService.getFAQsByCategory(cat));
        }
        model.addAttribute("faqsByCategory", faqsByCategory);
        return "faq";
    }

    /**
     * API: Process chat message
     */
    @PostMapping("/api/chat")
    @ResponseBody
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        if (request.getMessage() == null || request.getMessage().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        String sessionId = request.getSessionId() != null ? request.getSessionId() : "anonymous";
        ChatResponse response = chatbotService.processMessage(request.getMessage(), sessionId);
        return ResponseEntity.ok(response);
    }

    /**
     * API: Get chat history for a session
     */
    @GetMapping("/api/chat/history/{sessionId}")
    @ResponseBody
    public ResponseEntity<List<ChatHistory>> getChatHistory(@PathVariable String sessionId) {
        return ResponseEntity.ok(chatbotService.getChatHistory(sessionId));
    }

    /**
     * API: Get categories
     */
    @GetMapping("/api/categories")
    @ResponseBody
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(chatbotService.getAllCategories());
    }

    /**
     * API: Get FAQs by category
     */
    @GetMapping("/api/faq/{category}")
    @ResponseBody
    public ResponseEntity<List<FAQ>> getFAQsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(chatbotService.getFAQsByCategory(category));
    }

    /**
     * API: Rate a response
     */
    @PostMapping("/api/chat/rate")
    @ResponseBody
    public ResponseEntity<Map<String, String>> rateResponse(@RequestBody Map<String, Object> rateRequest) {
        Long chatId = Long.valueOf(rateRequest.get("chatId").toString());
        Integer rating = Integer.valueOf(rateRequest.get("rating").toString());
        chatbotService.rateResponse(chatId, rating);
        return ResponseEntity.ok(Map.of("status", "success"));
    }
}
