package com.incidentbuddy.incident_management.configs;

import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiConfig {
    private final MistralAiChatModel chatModel;

    @Autowired
    public AiConfig(MistralAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getPrompt(String message) {
        return this.chatModel.call(message);
    }
}