package com.college.chatbot.service;

import com.college.chatbot.model.*;
import com.college.chatbot.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Core Chatbot Service - Rule-Based Pattern Matching Engine
 * Uses keyword matching, fuzzy matching, and synonym expansion
 */
@Service
public class ChatbotService {

    private static final Logger logger = LoggerFactory.getLogger(ChatbotService.class);

    @Autowired
    private FAQRepository faqRepository;

    @Autowired
    private ChatHistoryRepository chatHistoryRepository;

    // Synonym map for better matching
    private static final Map<String, List<String>> SYNONYMS = new HashMap<>();

    static {
        SYNONYMS.put("fee", Arrays.asList("fees", "cost", "tuition", "charges", "price", "expense", "payment", "amount"));
        SYNONYMS.put("admission", Arrays.asList("admissions", "enroll", "enrollment", "register", "registration", "apply", "application", "join", "entry"));
        SYNONYMS.put("course", Arrays.asList("courses", "program", "programs", "programme", "programmes", "branch", "branches", "stream", "department", "departments", "degree"));
        SYNONYMS.put("placement", Arrays.asList("placements", "job", "jobs", "career", "careers", "recruit", "recruitment", "company", "companies", "package", "salary"));
        SYNONYMS.put("hostel", Arrays.asList("hostels", "accommodation", "residence", "room", "rooms", "dormitory", "dorm", "lodging", "stay", "boarding"));
        SYNONYMS.put("scholarship", Arrays.asList("scholarships", "financial", "aid", "concession", "discount", "merit", "freeships", "freeship"));
        SYNONYMS.put("facility", Arrays.asList("facilities", "infrastructure", "amenities", "resources", "lab", "labs", "library", "canteen", "sports", "wifi", "gym"));
        SYNONYMS.put("exam", Arrays.asList("exams", "examination", "examinations", "test", "tests", "assessment"));
        SYNONYMS.put("contact", Arrays.asList("phone", "email", "address", "location", "reach", "visit", "helpline", "number", "call", "map", "direction"));
        SYNONYMS.put("faculty", Arrays.asList("teacher", "teachers", "professor", "professors", "staff", "instructor", "hod", "dean", "mentor"));
        SYNONYMS.put("timing", Arrays.asList("time", "hours", "schedule", "duration", "when", "open", "close", "working"));
        SYNONYMS.put("document", Arrays.asList("documents", "certificate", "certificates", "requirement", "requirements", "required", "needed", "eligibility"));
        SYNONYMS.put("event", Arrays.asList("events", "fest", "festival", "cultural", "technical", "seminar", "workshop", "competition"));
        SYNONYMS.put("transport", Arrays.asList("bus", "buses", "shuttle", "vehicle", "conveyance", "travel", "route", "pick"));
    }

    // Greeting patterns
    private static final List<String> GREETINGS = Arrays.asList(
            "hi", "hello", "hey", "good morning", "good afternoon", "good evening",
            "greetings", "howdy", "what's up", "whats up", "sup", "yo", "hola", "namaste"
    );

    // Farewell patterns
    private static final List<String> FAREWELLS = Arrays.asList(
            "bye", "goodbye", "see you", "take care", "thanks", "thank you",
            "thankyou", "thank u", "thnx", "thx", "ok bye", "okay bye", "cya", "quit", "exit"
    );

    /**
     * Process user message and generate response
     */
    public ChatResponse processMessage(String userMessage, String sessionId) {
        logger.info("Processing message: '{}' for session: {}", userMessage, sessionId);

        String cleanMessage = preprocessMessage(userMessage);

        // Check for greetings
        if (isGreeting(cleanMessage)) {
            return createResponse(
                    "👋 Hello! Welcome to **Smart College Enquiry Chatbot**! I'm here to help you with information about our college. You can ask me about:\n\n" +
                    "📚 **Courses & Programs**\n" +
                    "💰 **Fees & Scholarships**\n" +
                    "📝 **Admissions**\n" +
                    "🏢 **Facilities & Infrastructure**\n" +
                    "🎓 **Placements & Career**\n" +
                    "🏠 **Hostel & Transport**\n" +
                    "📞 **Contact Information**\n\n" +
                    "How can I help you today?",
                    "Greeting", 1.0,
                    Arrays.asList("Tell me about courses", "What are the fees?", "Admission process", "Placement details"),
                    sessionId, userMessage
            );
        }

        // Check for farewells
        if (isFarewell(cleanMessage)) {
            return createResponse(
                    "👋 Thank you for using our College Enquiry Chatbot! Have a great day! 😊\n\n" +
                    "If you have more questions, feel free to come back anytime!",
                    "Farewell", 1.0,
                    Arrays.asList("Start a new chat"),
                    sessionId, userMessage
            );
        }

        // Perform rule-based matching
        MatchResult matchResult = findBestMatch(cleanMessage);

        if (matchResult != null && matchResult.confidence >= 0.3) {
            // Increment hit count
            FAQ matchedFaq = matchResult.faq;
            matchedFaq.setHitCount(matchedFaq.getHitCount() + 1);
            faqRepository.save(matchedFaq);

            // Get related suggestions
            List<String> suggestions = getRelatedSuggestions(matchedFaq.getCategory(), matchedFaq.getId());

            return createResponse(
                    matchResult.faq.getAnswer(),
                    matchResult.faq.getCategory(),
                    matchResult.confidence,
                    suggestions,
                    sessionId, userMessage
            );
        }

        // No match found
        List<String> defaultSuggestions = Arrays.asList(
                "Courses offered", "Fee structure", "Admission process",
                "Placement details", "Hostel facilities", "Contact information"
        );

        return createResponse(
                "🤔 I'm sorry, I couldn't find a specific answer to your question. Here are some things I can help you with:\n\n" +
                "• **Courses & Programs** - Available courses, eligibility, duration\n" +
                "• **Fees** - Fee structure, payment options\n" +
                "• **Admissions** - Process, dates, documents required\n" +
                "• **Placements** - Companies, packages, placement records\n" +
                "• **Facilities** - Labs, library, sports, hostel\n" +
                "• **Contact** - Address, phone, email\n\n" +
                "Please try rephrasing your question or click on the suggestions below!",
                "Unknown", 0.0,
                defaultSuggestions,
                sessionId, userMessage
        );
    }

    /**
     * Find the best matching FAQ using keyword matching and scoring
     */
    private MatchResult findBestMatch(String cleanMessage) {
        List<FAQ> allFAQs = faqRepository.findByIsActiveTrue();
        String[] messageWords = cleanMessage.split("\\s+");

        MatchResult bestMatch = null;

        for (FAQ faq : allFAQs) {
            double score = calculateMatchScore(cleanMessage, messageWords, faq);
            if (bestMatch == null || score > bestMatch.confidence) {
                bestMatch = new MatchResult(faq, score);
            }
        }

        return bestMatch;
    }

    /**
     * Calculate match score between user message and a FAQ
     */
    private double calculateMatchScore(String cleanMessage, String[] messageWords, FAQ faq) {
        double score = 0.0;

        String faqQuestion = faq.getQuestion().toLowerCase().trim();
        String faqKeywords = faq.getKeywords() != null ? faq.getKeywords().toLowerCase() : "";
        String faqCategory = faq.getCategory().toLowerCase();

        // 1. Exact match check (highest score)
        if (cleanMessage.equals(faqQuestion)) {
            return 1.0;
        }

        // 2. Substring containment check
        if (faqQuestion.contains(cleanMessage) || cleanMessage.contains(faqQuestion)) {
            score += 0.6;
        }

        // 3. Keyword matching
        String[] faqKeywordArray = faqKeywords.split("[,\\s]+");
        int keywordMatches = 0;
        int totalKeywords = faqKeywordArray.length;

        for (String word : messageWords) {
            if (word.length() < 2) continue;

            // Direct keyword match
            for (String keyword : faqKeywordArray) {
                if (keyword.trim().isEmpty()) continue;
                if (word.equals(keyword.trim()) || keyword.trim().contains(word) || word.contains(keyword.trim())) {
                    keywordMatches++;
                    break;
                }
            }

            // Synonym expansion matching
            for (Map.Entry<String, List<String>> entry : SYNONYMS.entrySet()) {
                String baseWord = entry.getKey();
                List<String> synonyms = entry.getValue();

                boolean wordMatchesSynonym = word.equals(baseWord) || synonyms.contains(word);
                boolean faqMatchesSynonym = faqKeywords.contains(baseWord) ||
                        synonyms.stream().anyMatch(faqKeywords::contains) ||
                        faqCategory.contains(baseWord);

                if (wordMatchesSynonym && faqMatchesSynonym) {
                    score += 0.15;
                }
            }
        }

        // Add keyword match ratio to score
        if (totalKeywords > 0 && keywordMatches > 0) {
            score += (double) keywordMatches / totalKeywords * 0.5;
        }

        // 4. Category matching
        for (String word : messageWords) {
            if (word.length() < 2) continue;
            if (faqCategory.contains(word)) {
                score += 0.1;
            }
        }

        // 5. Word overlap with question
        String[] questionWords = faqQuestion.split("\\s+");
        int questionOverlap = 0;
        for (String mw : messageWords) {
            if (mw.length() < 3) continue;
            for (String qw : questionWords) {
                if (mw.equals(qw) || (mw.length() > 3 && qw.startsWith(mw)) || (qw.length() > 3 && mw.startsWith(qw))) {
                    questionOverlap++;
                    break;
                }
            }
        }
        if (questionWords.length > 0) {
            score += (double) questionOverlap / questionWords.length * 0.3;
        }

        // 6. Priority bonus
        if (faq.getPriorityScore() != null && faq.getPriorityScore() > 0) {
            score += faq.getPriorityScore() * 0.02;
        }

        return Math.min(score, 1.0);
    }

    /**
     * Get related FAQ suggestions based on category
     */
    private List<String> getRelatedSuggestions(String category, Long excludeId) {
        List<FAQ> relatedFaqs = faqRepository.findByCategoryAndIsActiveTrue(category);
        List<String> suggestions = relatedFaqs.stream()
                .filter(f -> !f.getId().equals(excludeId))
                .limit(3)
                .map(FAQ::getQuestion)
                .collect(Collectors.toList());

        // If less than 3, add some general ones
        if (suggestions.size() < 3) {
            List<String> general = Arrays.asList("Tell me about courses", "Fee structure", "Contact details");
            for (String g : general) {
                if (suggestions.size() >= 3) break;
                if (!suggestions.contains(g)) suggestions.add(g);
            }
        }
        return suggestions;
    }

    /**
     * Create response and save to chat history
     */
    private ChatResponse createResponse(String message, String category, double confidence,
                                         List<String> suggestions, String sessionId, String userMessage) {
        // Save to history
        ChatHistory history = new ChatHistory(sessionId, userMessage, message, category, confidence);
        history.setIsResolved(confidence >= 0.3);
        chatHistoryRepository.save(history);

        return new ChatResponse(message, category, confidence, suggestions);
    }

    /**
     * Preprocess user message - lowercase, remove special chars
     */
    private String preprocessMessage(String message) {
        if (message == null) return "";
        return message.toLowerCase().trim()
                .replaceAll("[^a-zA-Z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    /**
     * Check if message is a greeting
     */
    private boolean isGreeting(String message) {
        for (String greeting : GREETINGS) {
            if (message.equals(greeting) || message.startsWith(greeting + " ") || message.endsWith(" " + greeting)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if message is a farewell
     */
    private boolean isFarewell(String message) {
        for (String farewell : FAREWELLS) {
            if (message.equals(farewell) || message.startsWith(farewell + " ") || message.contains(farewell)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get chat history for a session
     */
    public List<ChatHistory> getChatHistory(String sessionId) {
        return chatHistoryRepository.findBySessionIdOrderByTimestampAsc(sessionId);
    }

    /**
     * Get all FAQ categories
     */
    public List<String> getAllCategories() {
        return faqRepository.findAllActiveCategories();
    }

    /**
     * Get FAQs by category
     */
    public List<FAQ> getFAQsByCategory(String category) {
        return faqRepository.findByCategoryAndIsActiveTrue(category);
    }

    /**
     * Rate a chat response
     */
    public void rateResponse(Long chatId, Integer rating) {
        chatHistoryRepository.findById(chatId).ifPresent(chat -> {
            chat.setUserRating(rating);
            chatHistoryRepository.save(chat);
        });
    }

    // Inner class for match results
    private static class MatchResult {
        FAQ faq;
        double confidence;

        MatchResult(FAQ faq, double confidence) {
            this.faq = faq;
            this.confidence = confidence;
        }
    }
}
