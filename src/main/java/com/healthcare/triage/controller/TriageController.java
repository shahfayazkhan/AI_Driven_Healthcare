package com.healthcare.triage.controller;

import com.healthcare.triage.dto.TriageRequestDto;
import com.healthcare.triage.dto.TriageResponseDto;
import com.healthcare.triage.service.TriageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/triage")
@Tag(name = "Clinical Triage AI", description = "AI-Driven Medical Triage & Severity Evaluation Endpoints")
public class TriageController {

    private static final Logger log = LoggerFactory.getLogger(TriageController.class);

    private final TriageService triageService;

    public TriageController(TriageService triageService) {
        this.triageService = triageService;
    }

    @PostMapping("/assess")
    @Operation(
        summary = "Assess Patient Symptoms using Spring AI",
        description = "Evaluates symptom descriptions, duration, and pain score. Categorizes severity (EMERGENCY, URGENT, ROUTINE, MILD), recommends appropriate specialist (e.g. Cardiologist), and optionally auto-books the next available doctor slot.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Successfully generated AI Triage Assessment",
                content = @Content(schema = @Schema(implementation = TriageResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid symptom input request")
        }
    )
    public ResponseEntity<TriageResponseDto> assessSymptoms(@Valid @RequestBody TriageRequestDto request) {
        log.info("Received triage request for symptoms: {}", request.getSymptoms());
        TriageResponseDto response = triageService.performTriage(request);
        return ResponseEntity.ok(response);
    }
}
