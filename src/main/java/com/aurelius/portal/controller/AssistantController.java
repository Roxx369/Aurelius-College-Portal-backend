package com.aurelius.portal.controller;

import com.aurelius.portal.dto.ApiResponse;
import com.aurelius.portal.dto.AssistantRequest;
import com.aurelius.portal.dto.AssistantResponse;
import com.aurelius.portal.service.AssistantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final AssistantService assistantService;

    public AssistantController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ApiResponse<AssistantResponse>> chat(
            @RequestHeader(value = "X-Student-Id", required = false) String studentId,
            @Valid @RequestBody AssistantRequest request) {
        if (studentId == null || studentId.isBlank()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error("Student identity is required"));
        }
        try {
            return ResponseEntity.ok(ApiResponse.ok("Assistant response generated", assistantService.answer(studentId.trim(), request.getQuestion().trim())));
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ApiResponse.error(exception.getMessage()));
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(ApiResponse.error("Academic assistant is temporarily unavailable"));
        }
    }
}