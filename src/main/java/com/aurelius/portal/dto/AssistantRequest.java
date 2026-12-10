package com.aurelius.portal.dto;

import jakarta.validation.constraints.NotBlank;

public class AssistantRequest {

    @NotBlank(message = "Question is required")
    private String question;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}