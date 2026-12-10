package com.aurelius.portal.dto;

import java.util.List;

public class AssistantResponse {

    private String answer;
    private String intent;
    private boolean aiGenerated;
    private List<String> contextSources;

    public AssistantResponse() {}

    public AssistantResponse(String answer, String intent, boolean aiGenerated, List<String> contextSources) {
        this.answer = answer;
        this.intent = intent;
        this.aiGenerated = aiGenerated;
        this.contextSources = contextSources;
    }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }

    public String getIntent() { return intent; }
    public void setIntent(String intent) { this.intent = intent; }

    public boolean isAiGenerated() { return aiGenerated; }
    public void setAiGenerated(boolean aiGenerated) { this.aiGenerated = aiGenerated; }

    public List<String> getContextSources() { return contextSources; }
    public void setContextSources(List<String> contextSources) { this.contextSources = contextSources; }
}