package com.campus.health.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Chatbot class providing AI-powered health counseling
 */
public class Chatbot {
    private Map<String, List<String>> responses;
    private List<String> greetings;
    private List<String> farewells;
    private Random random;
    
    public Chatbot() {
        this.random = new Random();
        initializeResponses();
    }
    
    private void initializeResponses() {
        responses = new HashMap<>();
        
        // Health-related responses
        responses.put("headache", Arrays.asList(
            "For headaches, try to rest in a quiet, dark room. Stay hydrated and consider taking a mild pain reliever if needed. If headaches persist or are severe, please consult a doctor.",
            "Headaches can be caused by stress, dehydration, or lack of sleep. Make sure you're getting enough rest and drinking plenty of water. If symptoms continue, schedule an appointment with a healthcare professional."
        ));
        
        responses.put("fever", Arrays.asList(
            "For fever, rest and stay hydrated. Monitor your temperature regularly. If fever exceeds 103°F (39.4°C) or persists for more than 3 days, seek medical attention immediately.",
            "Fever is your body's natural response to infection. Get plenty of rest, drink fluids, and take fever-reducing medication if recommended. Contact a healthcare provider if symptoms worsen."
        ));
        
        responses.put("stress", Arrays.asList(
            "Stress is common among students and staff. Try relaxation techniques like deep breathing, meditation, or light exercise. Consider talking to a counselor if stress becomes overwhelming.",
            "Managing stress is important for your overall health. Regular exercise, adequate sleep, and time management can help. Our campus counseling services are also available for additional support."
        ));
        
        responses.put("cold", Arrays.asList(
            "For common cold symptoms, get plenty of rest, stay hydrated, and consider over-the-counter medications for symptom relief. If symptoms worsen or last more than 10 days, consult a doctor.",
            "Cold symptoms typically resolve within 7-10 days. Rest, fluids, and symptom management are key. Wash hands frequently to prevent spreading to others."
        ));
        
        responses.put("appointment", Arrays.asList(
            "You can book a doctor appointment through your dashboard. Choose 'Book Doctor Appointment' and select your preferred time and reason for visit.",
            "To schedule an appointment, use the appointment booking system in your user menu. You'll be able to see available doctors and time slots."
        ));
        
        responses.put("emergency", Arrays.asList(
            "If this is a medical emergency, please call emergency services immediately or go to the nearest emergency room. For urgent but non-emergency concerns, contact campus health services.",
            "For life-threatening emergencies, call 911 immediately. For urgent health concerns during campus hours, visit the health center directly."
        ));
        
        greetings = Arrays.asList(
            "Hello! I'm your campus health counselor. How can I help you today?",
            "Hi there! I'm here to provide basic health guidance. What's on your mind?",
            "Welcome to the health counseling service. How are you feeling today?"
        );
        
        farewells = Arrays.asList(
            "Take care of yourself! Remember, if you have serious health concerns, please consult with a healthcare professional.",
            "Stay healthy! Don't hesitate to reach out to campus health services if you need professional medical attention.",
            "Thank you for chatting. Remember to prioritize your health and well-being!"
        );
    }
    
    public String getResponse(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "I'm here to help with your health-related questions. Please tell me how you're feeling or what concerns you have.";
        }
        
        String lowerInput = input.toLowerCase();
        
        // Check for greetings
        if (lowerInput.contains("hello") || lowerInput.contains("hi") || lowerInput.contains("hey")) {
            return getRandomResponse(greetings);
        }
        
        // Check for farewells
        if (lowerInput.contains("bye") || lowerInput.contains("goodbye") || lowerInput.contains("exit")) {
            return getRandomResponse(farewells);
        }
        
        // Check for specific health topics
        for (String keyword : responses.keySet()) {
            if (lowerInput.contains(keyword)) {
                return getRandomResponse(responses.get(keyword));
            }
        }
        
        // Default response for unrecognized input
        return "I understand you have a health concern. While I can provide general guidance, I recommend speaking with a healthcare professional for personalized advice. You can book an appointment through your dashboard, or if it's urgent, contact campus health services directly.";
    }
    
    private String getRandomResponse(List<String> responseList) {
        return responseList.get(random.nextInt(responseList.size()));
    }
    
    public void startChat() {
        System.out.println("\n=== HEALTH COUNSELOR CHAT ===");
        System.out.println(getRandomResponse(greetings));
        System.out.println("Type 'exit' or 'bye' to end the conversation.\n");
    }
}