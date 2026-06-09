package com.college.chatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Smart College Enquiry Chatbot System
 * Main Application Entry Point
 */
@SpringBootApplication
public class ChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatbotApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Smart College Enquiry Chatbot Started!");
        System.out.println("  Visit: http://localhost:8080");
        System.out.println("  Admin: http://localhost:8080/admin");
        System.out.println("========================================\n");
    }
}
