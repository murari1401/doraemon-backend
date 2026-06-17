package com.doraemon.ai;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class InteractionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String prompt;
    private String assignedGadget;
    private LocalDateTime timestamp;

    public InteractionLog() {
    }

    public InteractionLog(String prompt, String assignedGadget) {
        this.prompt = prompt;
        this.assignedGadget = assignedGadget;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getPrompt() { return prompt; }
    public String getAssignedGadget() { return assignedGadget; }
    public LocalDateTime getTimestamp() { return timestamp; }
}