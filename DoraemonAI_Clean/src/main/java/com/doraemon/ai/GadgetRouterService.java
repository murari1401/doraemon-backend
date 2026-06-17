package com.doraemon.ai;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GadgetRouterService {
    private static final Map<String, GadgetType> ROUTING_TABLE;

    static {
        Map<String, GadgetType> tempMap = new ConcurrentHashMap<>();

        tempMap.put("draw", GadgetType.IMAGE_GENERATOR);
        tempMap.put("image", GadgetType.IMAGE_GENERATOR);
        tempMap.put("generate", GadgetType.IMAGE_GENERATOR);
        tempMap.put("illustration", GadgetType.IMAGE_GENERATOR);

        tempMap.put("study", GadgetType.STUDY_HELPER);
        tempMap.put("memorize", GadgetType.STUDY_HELPER);
        tempMap.put("syllabus", GadgetType.STUDY_HELPER);
        tempMap.put("upsc", GadgetType.STUDY_HELPER);

        tempMap.put("math", GadgetType.MATH_SOLVER);
        tempMap.put("calculate", GadgetType.MATH_SOLVER);
        tempMap.put("equation", GadgetType.MATH_SOLVER);

        tempMap.put("code", GadgetType.CODE_ASSISTANT);
        tempMap.put("java", GadgetType.CODE_ASSISTANT);
        tempMap.put("mysql", GadgetType.CODE_ASSISTANT);
        tempMap.put("backend", GadgetType.CODE_ASSISTANT);

        ROUTING_TABLE = Collections.unmodifiableMap(tempMap);
    }

    public GadgetType routePrompt(String userInput) {
        if (userInput == null || userInput.isBlank()) {
            return GadgetType.GENERAL_CHAT;
        }

        String cleanInput = userInput.toLowerCase();

        for (Map.Entry<String, GadgetType> entry : ROUTING_TABLE.entrySet()) {
            if (cleanInput.contains(entry.getKey())) {
                return entry.getValue();
            }
        }

        return GadgetType.GENERAL_CHAT;
    }
}