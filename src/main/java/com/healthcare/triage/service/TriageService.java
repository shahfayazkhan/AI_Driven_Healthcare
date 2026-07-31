package com.healthcare.triage.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.triage.domain.entity.Patient;
import com.healthcare.triage.domain.entity.TriageAssessment;
import com.healthcare.triage.domain.enums.SeverityLevel;
import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.dto.*;
import com.healthcare.triage.repository.PatientRepository;
import com.healthcare.triage.repository.TriageAssessmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
public class TriageService {

    private static final Logger log = LoggerFactory.getLogger(TriageService.class);

    private final TriageAssessmentRepository triageAssessmentRepository;
    private final PatientRepository patientRepository;
    private final BookingService bookingService;
    private final TelegramNotificationService telegramNotificationService;
    private final ObjectMapper objectMapper;
    private final ChatClient.Builder chatClientBuilder;

    @Value("${spring.ai.openai.api-key:demo-key-fallback}")
    private String apiKey;

    public TriageService(TriageAssessmentRepository triageAssessmentRepository, PatientRepository patientRepository, BookingService bookingService, TelegramNotificationService telegramNotificationService, ObjectMapper objectMapper, ChatClient.Builder chatClientBuilder) {
        this.triageAssessmentRepository = triageAssessmentRepository;
        this.patientRepository = patientRepository;
        this.bookingService = bookingService;
        this.telegramNotificationService = telegramNotificationService;
        this.objectMapper = objectMapper;
        this.chatClientBuilder = chatClientBuilder;
    }

    @Transactional
    public TriageResponseDto performTriage(TriageRequestDto request) {
        log.info("Performing AI medical triage assessment for symptoms: {}", request.getSymptoms());

        TriageResultInternal aiResult = evaluateSymptoms(request);

        Patient patient = resolvePatient(request);

        TriageAssessment assessment = TriageAssessment.builder()
                .patient(patient)
                .reportedSymptoms(request.getSymptoms())
                .symptomDuration(request.getDuration() != null ? request.getDuration() : "Unspecified")
                .reportedPainScore(request.getPainScore() != null ? request.getPainScore() : 5)
                .severity(aiResult.severity)
                .recommendedSpecialty(aiResult.recommendedSpecialty)
                .potentialConditions(String.join(", ", aiResult.potentialConditions))
                .aiAnalysisSummary(aiResult.aiAnalysisSummary)
                .homeCareAdvice(aiResult.homeCareAdvice)
                .isEmergencyAlertTriggered(aiResult.severity == SeverityLevel.EMERGENCY)
                .build();

        assessment = triageAssessmentRepository.save(assessment);

        if (aiResult.severity == SeverityLevel.EMERGENCY) {
            String telegramChatId = patient != null ? patient.getTelegramChatId() : null;
            String patientName = patient != null ? patient.getFullName() : request.getPatientName();
            telegramNotificationService.sendEmergencyAlert(assessment, patientName, telegramChatId);
        }

        List<DoctorDto> availableSpecialists = bookingService.getDoctorsBySpecialty(aiResult.recommendedSpecialty);

        AppointmentResponseDto autoBooked = null;
        if (Boolean.TRUE.equals(request.getAutoBookAppointment()) && patient != null && !availableSpecialists.isEmpty()) {
            autoBooked = bookingService.autoBookNextAvailableSlot(
                    patient.getId(),
                    aiResult.recommendedSpecialty,
                    assessment.getId(),
                    "Auto-booked following AI Triage assessment"
            );
        }

        return TriageResponseDto.builder()
                .assessmentId(assessment.getId())
                .severityLevel(aiResult.severity)
                .severityDescription(aiResult.severity.getDescription())
                .recommendedSpecialty(aiResult.recommendedSpecialty)
                .recommendedSpecialtyName(aiResult.recommendedSpecialty.getDisplayName())
                .potentialConditions(aiResult.potentialConditions)
                .aiAnalysisSummary(aiResult.aiAnalysisSummary)
                .homeCareAdvice(aiResult.homeCareAdvice)
                .isEmergency(aiResult.severity == SeverityLevel.EMERGENCY)
                .emergencyActionMessage(aiResult.severity == SeverityLevel.EMERGENCY ?
                        "CRITICAL: Immediate medical evaluation is required. Please go to the nearest Emergency Room or call emergency medical services (911)." : null)
                .assessmentTime(LocalDateTime.now())
                .autoBookedAppointment(autoBooked)
                .availableSpecialists(availableSpecialists)
                .build();
    }

    private TriageResultInternal evaluateSymptoms(TriageRequestDto request) {
        if (isAiAvailable()) {
            try {
                return callSpringAi(request);
            } catch (Exception e) {
                log.warn("Spring AI call encountered issue ({}), falling back to Heuristic AI Triage Engine.", e.getMessage());
            }
        }
        return evaluateHeuristically(request);
    }

    private boolean isAiAvailable() {
        return apiKey != null && !apiKey.isBlank() && !apiKey.contains("demo-key-fallback");
    }

    private TriageResultInternal callSpringAi(TriageRequestDto request) {
        String prompt = String.format("""
                You are an advanced medical triage AI assistant. Analyze the patient's symptoms below and categorize severity.
                
                Patient Details:
                - Name/Age/Gender: %s, %d years old, %s
                - Reported Symptoms: %s
                - Symptom Duration: %s
                - Pain Score (1-10): %d
                - Additional Notes: %s
                
                Available Specialist Categories: GENERAL_PRACTITIONER, CARDIOLOGY, NEUROLOGY, DERMATOLOGY, ORTHOPEDICS, PULMONOLOGY, PEDIATRICS, PSYCHIATRY
                Available Severity Levels: EMERGENCY, URGENT, ROUTINE, MILD
                
                Respond strictly in JSON format with fields:
                {
                  "severity": "EMERGENCY|URGENT|ROUTINE|MILD",
                  "recommendedSpecialty": "CARDIOLOGY|NEUROLOGY|GENERAL_PRACTITIONER|...",
                  "potentialConditions": ["Condition 1", "Condition 2"],
                  "aiAnalysisSummary": "Detailed clinical reasoning summary...",
                  "homeCareAdvice": "Immediate advice or home care guidelines..."
                }
                """,
                request.getPatientName() != null ? request.getPatientName() : "Patient",
                request.getAge() != null ? request.getAge() : 35,
                request.getGender() != null ? request.getGender() : "Unspecified",
                request.getSymptoms(),
                request.getDuration() != null ? request.getDuration() : "Recent",
                request.getPainScore() != null ? request.getPainScore() : 5,
                request.getAdditionalNotes() != null ? request.getAdditionalNotes() : "None"
        );

        ChatClient chatClient = chatClientBuilder.build();
        String jsonResponse = chatClient.prompt().user(prompt).call().content();

        try {
            return objectMapper.readValue(jsonResponse, TriageResultInternal.class);
        } catch (Exception e) {
            log.error("Failed to parse JSON response from Spring AI: {}", jsonResponse);
            return evaluateHeuristically(request);
        }
    }

    private TriageResultInternal evaluateHeuristically(TriageRequestDto request) {
        String s = request.getSymptoms().toLowerCase(Locale.ROOT);
        int pain = request.getPainScore() != null ? request.getPainScore() : 5;

        SeverityLevel severity = SeverityLevel.ROUTINE;
        SpecialtyType specialty = SpecialtyType.GENERAL_PRACTITIONER;
        List<String> conditions = new ArrayList<>();
        String summary;
        String advice;

        if (s.contains("chest pain") || s.contains("heart") || s.contains("palpitations") || s.contains("left arm pain") || s.contains("shortness of breath")) {
            if (pain >= 7 || s.contains("chest pain")) {
                severity = SeverityLevel.EMERGENCY;
                specialty = SpecialtyType.CARDIOLOGY;
                conditions.addAll(Arrays.asList("Acute Coronary Syndrome", "Angina Pectoris", "Myocardial Infarction Rule-out"));
                summary = "AI Triage analysis detected acute cardiac indicators (chest discomfort/pain, shortness of breath) with high severity risk.";
                advice = "SEEK IMMEDIATE EMERGENCY CARE. Do not drive yourself. Call 911 or visit the nearest ER immediately.";
            } else {
                severity = SeverityLevel.URGENT;
                specialty = SpecialtyType.CARDIOLOGY;
                conditions.addAll(Arrays.asList("Arrhythmia", "Hypertension", "Non-cardiac chest discomfort"));
                summary = "Patient reports cardiac/chest symptoms requiring prompt specialist evaluation within 24 hours.";
                advice = "Rest, avoid strenuous exertion, monitor pulse rate, and consult with a Cardiologist urgently.";
            }
        } else if (s.contains("headache") || s.contains("migraine") || s.contains("dizziness") || s.contains("numbness") || s.contains("seizure") || s.contains("stroke")) {
            if (s.contains("seizure") || s.contains("numbness") || pain >= 8) {
                severity = SeverityLevel.EMERGENCY;
                specialty = SpecialtyType.NEUROLOGY;
                conditions.addAll(Arrays.asList("Transient Ischemic Attack", "Severe Migraine with Aura", "Intracranial Evaluation Needed"));
                summary = "Severe neurological presentation identified with potential acute neurological compromise.";
                advice = "Immediate neurological assessment required in an emergency facility.";
            } else {
                severity = SeverityLevel.URGENT;
                specialty = SpecialtyType.NEUROLOGY;
                conditions.addAll(Arrays.asList("Tension Headache", "Migraine", "Vascular Headache"));
                summary = "Persistent neurological discomfort requiring specialist consultation.";
                advice = "Stay hydrated, rest in a quiet dark room, avoid bright screens, and meet a Neurologist.";
            }
        } else if (s.contains("cough") || s.contains("wheezing") || s.contains("asthma") || s.contains("breathing")) {
            if (pain >= 7 || s.contains("breathing")) {
                severity = SeverityLevel.URGENT;
                specialty = SpecialtyType.PULMONOLOGY;
                conditions.addAll(Arrays.asList("Acute Bronchitis", "Asthma Exacerbation", "Pneumonia"));
                summary = "Respiratory symptoms present with potential airflow limitation.";
                advice = "Monitor oxygen levels, stay upright, and schedule a specialist appointment immediately.";
            } else {
                severity = SeverityLevel.ROUTINE;
                specialty = SpecialtyType.PULMONOLOGY;
                conditions.addAll(Arrays.asList("Upper Respiratory Infection", "Mild Bronchial Irritation"));
                summary = "Mild to moderate respiratory complaints suitable for outpatient follow-up.";
                advice = "Inhale steam, stay hydrated, use warm tea with honey.";
            }
        } else if (s.contains("rash") || s.contains("skin") || s.contains("itching") || s.contains("lesion") || s.contains("hives")) {
            severity = SeverityLevel.ROUTINE;
            specialty = SpecialtyType.DERMATOLOGY;
            conditions.addAll(Arrays.asList("Contact Dermatitis", "Allergic Urticaria", "Eczema Flare"));
            summary = "Dermatological symptom presentation without systemic compromise.";
            advice = "Avoid scratching, apply cool compresses, and consult a Dermatologist.";
        } else if (s.contains("joint") || s.contains("bone") || s.contains("knee") || s.contains("fracture") || s.contains("back pain") || s.contains("sprain")) {
            if (pain >= 8) {
                severity = SeverityLevel.URGENT;
                specialty = SpecialtyType.ORTHOPEDICS;
                conditions.addAll(Arrays.asList("Acute Musculoskeletal Trauma", "Joint Sprain", "Ligament Tear"));
                summary = "Significant musculoskeletal discomfort requiring orthopedic evaluation.";
                advice = "Apply RICE protocol (Rest, Ice, Compression, Elevation) and see an Orthopedist.";
            } else {
                severity = SeverityLevel.ROUTINE;
                specialty = SpecialtyType.ORTHOPEDICS;
                conditions.addAll(Arrays.asList("Lumbar Strain", "Tendinitis", "Mild Osteoarthritis"));
                summary = "Routine orthopedic discomfort suitable for standard outpatient care.";
                advice = "Gentle stretching, warm compresses, and ergonomic rest.";
            }
        } else {
            severity = pain >= 6 ? SeverityLevel.URGENT : (pain <= 3 ? SeverityLevel.MILD : SeverityLevel.ROUTINE);
            specialty = SpecialtyType.GENERAL_PRACTITIONER;
            conditions.addAll(Arrays.asList("General Fatigue", "Viral Syndrome", "Primary Care Consultation Needed"));
            summary = "General constitutional symptoms evaluated for primary care consultation.";
            advice = "Ensure proper rest, maintain fluid intake, and consult a General Practitioner for a comprehensive check-up.";
        }

        return new TriageResultInternal(severity, specialty, conditions, summary, advice);
    }

    private Patient resolvePatient(TriageRequestDto request) {
        if (request.getPatientId() != null) {
            return patientRepository.findById(request.getPatientId()).orElse(null);
        }
        if (request.getPatientName() != null && !request.getPatientName().isBlank()) {
            String defaultEmail = request.getPatientName().toLowerCase(Locale.ROOT).replaceAll("\\s+", ".") + "@healthcare.org";
            return patientRepository.findByEmail(defaultEmail)
                    .orElseGet(() -> patientRepository.save(Patient.builder()
                            .fullName(request.getPatientName())
                            .email(defaultEmail)
                            .age(request.getAge() != null ? request.getAge() : 30)
                            .gender(request.getGender() != null ? request.getGender() : "Other")
                            .build()));
        }
        return patientRepository.findAll().stream().findFirst().orElse(null);
    }

    private static class TriageResultInternal {
        final SeverityLevel severity;
        final SpecialtyType recommendedSpecialty;
        final List<String> potentialConditions;
        final String aiAnalysisSummary;
        final String homeCareAdvice;

        TriageResultInternal(SeverityLevel severity, SpecialtyType recommendedSpecialty, List<String> potentialConditions, String aiAnalysisSummary, String homeCareAdvice) {
            this.severity = severity;
            this.recommendedSpecialty = recommendedSpecialty;
            this.potentialConditions = potentialConditions;
            this.aiAnalysisSummary = aiAnalysisSummary;
            this.homeCareAdvice = homeCareAdvice;
        }
    }
}
