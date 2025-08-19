package com.incidentbuddy.incident_management.configs;

import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class AiConfig {
    private final MistralAiChatModel chatModel;

    public AiConfig(MistralAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getPrompt(String message) {
        return this.chatModel.call(message);
    }
}