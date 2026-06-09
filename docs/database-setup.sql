-- ============================================
-- Smart College Enquiry Chatbot - MySQL Setup
-- ============================================

-- Create Database
CREATE DATABASE IF NOT EXISTS college_chatbot;
USE college_chatbot;

-- Create FAQs Table
CREATE TABLE IF NOT EXISTS faqs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category VARCHAR(100) NOT NULL,
    question VARCHAR(500) NOT NULL,
    answer VARCHAR(2000) NOT NULL,
    keywords VARCHAR(1000),
    priority_score INT DEFAULT 0,
    hit_count INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_active (is_active),
    FULLTEXT INDEX idx_search (question, keywords, answer)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create Chat History Table
CREATE TABLE IF NOT EXISTS chat_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_id VARCHAR(100) NOT NULL,
    user_message VARCHAR(1000) NOT NULL,
    bot_response VARCHAR(2000) NOT NULL,
    matched_category VARCHAR(100),
    confidence_score DOUBLE,
    is_resolved BOOLEAN DEFAULT TRUE,
    user_rating INT CHECK (user_rating BETWEEN 1 AND 5),
    ip_address VARCHAR(50),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_session (session_id),
    INDEX idx_resolved (is_resolved),
    INDEX idx_timestamp (timestamp)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

