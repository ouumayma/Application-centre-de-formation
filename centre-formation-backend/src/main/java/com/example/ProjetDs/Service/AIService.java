package com.example.ProjetDs.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Collections;
import java.util.Map;

@Service
public class AIService {

    // TO-DO: Collez votre clé API Gemini ici (commence par AIza...)
    private static final String API_KEY = "AIzaSyAqyG4_AmBwKmtQtDK1jGnm5yIn2HYraBQ";

    private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key="
            + API_KEY;

    public String generateQuiz(String topic, int nbQuestions, String difficulty) {
        // USING MOCK DATA FOR TESTING - Replace with real API call when you have a
        // valid Gemini API key
        // To use real API: uncomment the code below and comment out the mock return

        return mockGeminiResponse(topic, nbQuestions, difficulty);

        // Uncomment this section when you have a valid Gemini API key:
        /*
         * if (API_KEY.equals("VOTRE_CLE_API_ICI") || API_KEY.isEmpty()) {
         * return mockGeminiResponse(topic, nbQuestions, difficulty);
         * }
         * return callGeminiApi(topic, nbQuestions, difficulty);
         */
    }

    private String callGeminiApi(String topic, int nbQuestions, String difficulty) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String prompt = String.format(
                    "Génère un quiz de %d questions sur le sujet '%s' (niveau %s). " +
                            "Le format de sortie DOIT être une liste JSON valide SANS balises markdown (comme ```json). "
                            +
                            "Retourne UNIQUEMENT le JSON brut. " +
                            "Chaque élément doit avoir la structure : { \"question\": \"...\", \"options\": [\"...\", \"...\", \"...\", \"...\"], \"answer\": \"...\" }",
                    nbQuestions, topic, difficulty);

            // Structure du corps de la requête pour Gemini
            Map<String, Object> requestBody = Map.of(
                    "contents", Collections.singletonList(Map.of(
                            "parts", Collections.singletonList(Map.of("text", prompt)))));

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(GEMINI_URL, entity, String.class);

            // Parsing de la réponse Gemini
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(response.getBody());
            String extractedText = rootNode.path("candidates").get(0).path("content").path("parts").get(0).path("text")
                    .asText();

            // Nettoyage Markdown ( ```json ... ``` )
            if (extractedText.contains("```")) {
                extractedText = extractedText.replaceAll("```json", "").replaceAll("```", "").trim();
            }

            // ÉTAPE CRUCIALE : Valider et "Minifier" le JSON
            // On le parse une première fois pour s'assurer qu'il est valide
            // Et on le ré-écrit en string compacte. Cela échappe correctement tous les
            // caractères spéciaux.
            try {
                JsonNode arrayNode = mapper.readTree(extractedText);
                return mapper.writeValueAsString(arrayNode);
            } catch (Exception e) {
                // Si Gemini a renvoyé du texte invalide qui n'est pas du JSON
                System.err.println("Gemini a renvoyé un JSON invalide: " + extractedText);
                return mockGeminiResponse(topic, nbQuestions, difficulty); // Fallback
            }

        } catch (Exception e) {
            e.printStackTrace();
            return mockGeminiResponse(topic, nbQuestions, difficulty); // Fallback en cas d'erreur
        }
    }

    private String mockGeminiResponse(String topic, int nbQuestions, String difficulty) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            java.util.List<Map<String, Object>> quizList = new java.util.ArrayList<>();

            // Generate the requested number of questions
            for (int i = 0; i < nbQuestions; i++) {
                Map<String, Object> question = new java.util.HashMap<>();

                // Build question text based on difficulty
                String questionText = "[DEMO] Question " + (i + 1) + " sur " + topic;
                if (difficulty.equalsIgnoreCase("facile")) {
                    questionText += " - Niveau débutant";
                } else if (difficulty.equalsIgnoreCase("moyen")) {
                    questionText += " - Niveau intermédiaire";
                } else {
                    questionText += " - Niveau avancé";
                }

                question.put("question", questionText);

                // Create options based on difficulty
                java.util.List<String> options = new java.util.ArrayList<>();
                if (difficulty.equalsIgnoreCase("facile")) {
                    options.add("Réponse A (facile)");
                    options.add("Réponse B");
                    options.add("Réponse C");
                    options.add("Réponse D");
                } else if (difficulty.equalsIgnoreCase("moyen")) {
                    options.add("Réponse A");
                    options.add("Réponse B (moyenne)");
                    options.add("Réponse C");
                    options.add("Réponse D");
                } else {
                    options.add("Réponse A");
                    options.add("Réponse B");
                    options.add("Réponse C (difficile)");
                    options.add("Réponse D");
                }

                question.put("options", options);

                // Alternate correct answers
                String[] answers = { "Réponse A", "Réponse B", "Réponse C", "Réponse D" };
                question.put("answer", answers[i % 4]);

                quizList.add(question);
            }

            // Convert to properly escaped JSON string
            return mapper.writeValueAsString(quizList);

        } catch (Exception e) {
            e.printStackTrace();
            // Fallback to minimal valid JSON
            return "[{\"question\":\"Error generating quiz\",\"options\":[\"A\",\"B\",\"C\",\"D\"],\"answer\":\"A\"}]";
        }
    }
}
