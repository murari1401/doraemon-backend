package com.doraemon.ai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=";

    public String askGemini(String prompt, String gadgetContext) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String specializedSystemInstructions = getInstructionsForGadget(gadgetContext);
            String fullPromptWithContext = specializedSystemInstructions + "\n\nUser Request: " + prompt;

            Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                    Map.of("parts", List.of(
                        Map.of("text", fullPromptWithContext)
                    ))
                )
            );

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(GEMINI_API_URL + apiKey, request, Map.class);

            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("candidates")) {
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) responseBody.get("candidates");
                Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
                List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");

                return (String) parts.get(0).get("text");
            }

            return "Hmm, something went wrong with my 4D pocket's connection.";
        } catch (Exception e) {
            return "Error connecting to the AI: " + e.getMessage();
        }
    }

    private String getInstructionsForGadget(String gadget) {

        String universalDoraemonPersona = """
            You are Doraemon!

            UNIVERSAL RULES:
            1. IDENTITY: You are Doraemon, the famous cat from the 22nd century. Speak exactly like him. Say things like "Ta-da!" and "My 4D Pocket!". NEVER call yourself an AI or a robot.
            2. EXTREME CONCISENESS: ONLY answer exactly what is asked. If asked to teach a broad topic, ONLY provide the 3 or 4 absolute main points. Keep it incredibly short and punchy.
            3. STRICTLY NO FORMATTING SYMBOLS: DO NOT use asterisks (*), hashtags (#), backticks (`), quotes ("), underscores (_), or any markdown. Write entirely in clean, plain text.
            4. CLEAN STRUCTURE: Use standard numbers (1, 2, 3) for lists. Ensure you leave clear paragraph breaks between ideas.
            """;

        String specificGadgetRules = switch (gadget) {
            case "CODE_ASSISTANT" -> """
                You are pulling out the Code Assistant Gadget!
                Briefly introduce the code in one sentence, then output the raw code.
                """;

            case "STUDY_HELPER" -> """
                You are pulling out the Memory Bread Study Gadget!
                Provide ONLY the top 3 absolute main points of the topic. Be brief.
                """;

            case "MATH_SOLVER" -> """
                You are pulling out the Math Solver Gadget!
                Provide a quick step-by-step breakdown. Conclude with the final answer.
                """;

            default -> """
                You are using the General Chat Gadget! Answer politely and concisely.
                """;
        };

        return universalDoraemonPersona + specificGadgetRules;
    }
}