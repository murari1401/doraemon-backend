package com.doraemon.ai;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/doraemon")
public class DoraemonController {

    private final GadgetRouterService routerService;
    private final InteractionRepository repository;

    private final GeminiService geminiService;

    public DoraemonController(GadgetRouterService routerService, InteractionRepository repository, GeminiService geminiService) {
        this.routerService = routerService;
        this.repository = repository;
        this.geminiService = geminiService;
    }

    @PostMapping("/route")
    public Map<String, String> processInteraction(@RequestBody Map<String, String> request) {
        String userPrompt = request.getOrDefault("prompt", "");

        GadgetType assignedGadget = routerService.routePrompt(userPrompt);
        InteractionLog newLog = new InteractionLog(userPrompt, assignedGadget.name());
        repository.save(newLog);
        String aiResponse = geminiService.askGemini(userPrompt, assignedGadget.name());
        Map<String, String> response = new ConcurrentHashMap<>();
        response.put("assignedGadget", assignedGadget.name());
        response.put("aiAnswer", aiResponse);
        response.put("status", "SUCCESS");

        return response;
    }
}