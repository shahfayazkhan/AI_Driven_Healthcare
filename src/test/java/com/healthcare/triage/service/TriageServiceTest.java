package com.healthcare.triage.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.triage.domain.entity.Patient;
import com.healthcare.triage.domain.entity.TriageAssessment;
import com.healthcare.triage.domain.enums.SeverityLevel;
import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.dto.TriageRequestDto;
import com.healthcare.triage.dto.TriageResponseDto;
import com.healthcare.triage.repository.PatientRepository;
import com.healthcare.triage.repository.TriageAssessmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.client.ChatClient;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TriageServiceTest {

    @Mock
    private TriageAssessmentRepository triageAssessmentRepository;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private BookingService bookingService;

    @Mock
    private TelegramNotificationService telegramNotificationService;

    @Mock
    private ChatClient.Builder chatClientBuilder;

    private ObjectMapper objectMapper;
    private TriageService triageService;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        triageService = new TriageService(
                triageAssessmentRepository,
                patientRepository,
                bookingService,
                telegramNotificationService,
                objectMapper,
                chatClientBuilder
        );
    }

    @Test
    @DisplayName("Should flag EMERGENCY and route to CARDIOLOGY for chest pain symptoms")
    void testPerformTriage_EmergencyCardiac() {
        TriageRequestDto request = TriageRequestDto.builder()
                .patientName("John Doe")
                .age(45)
                .gender("Male")
                .symptoms("Severe chest pain radiating to left arm with shortness of breath")
                .duration("30 minutes")
                .painScore(9)
                .autoBookAppointment(false)
                .build();

        Patient mockPatient = Patient.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@healthcare.org")
                .telegramChatId("123456789")
                .build();

        when(patientRepository.findByEmail(anyString())).thenReturn(Optional.of(mockPatient));
        when(triageAssessmentRepository.save(any(TriageAssessment.class))).thenAnswer(invocation -> {
            TriageAssessment saved = invocation.getArgument(0);
            saved.setId(100L);
            return saved;
        });
        when(bookingService.getDoctorsBySpecialty(SpecialtyType.CARDIOLOGY)).thenReturn(Collections.emptyList());

        TriageResponseDto response = triageService.performTriage(request);

        assertNotNull(response);
        assertEquals(SeverityLevel.EMERGENCY, response.getSeverityLevel());
        assertEquals(SpecialtyType.CARDIOLOGY, response.getRecommendedSpecialty());
        assertTrue(response.getIsEmergency());
        assertNotNull(response.getEmergencyActionMessage());
        assertTrue(response.getPotentialConditions().contains("Acute Coronary Syndrome"));

        verify(telegramNotificationService, times(1)).sendEmergencyAlert(any(TriageAssessment.class), eq("John Doe"), eq("123456789"));
    }

    @Test
    @DisplayName("Should route migraine symptoms to NEUROLOGY with URGENT severity")
    void testPerformTriage_UrgentNeurology() {
        TriageRequestDto request = TriageRequestDto.builder()
                .patientName("Jane Smith")
                .age(29)
                .gender("Female")
                .symptoms("Throbbing migraine headache with light sensitivity")
                .duration("2 hours")
                .painScore(6)
                .autoBookAppointment(false)
                .build();

        Patient mockPatient = Patient.builder()
                .id(2L)
                .fullName("Jane Smith")
                .email("jane.smith@healthcare.org")
                .build();

        when(patientRepository.findByEmail(anyString())).thenReturn(Optional.of(mockPatient));
        when(triageAssessmentRepository.save(any(TriageAssessment.class))).thenAnswer(invocation -> {
            TriageAssessment saved = invocation.getArgument(0);
            saved.setId(101L);
            return saved;
        });

        TriageResponseDto response = triageService.performTriage(request);

        assertNotNull(response);
        assertEquals(SeverityLevel.URGENT, response.getSeverityLevel());
        assertEquals(SpecialtyType.NEUROLOGY, response.getRecommendedSpecialty());
        assertFalse(response.getIsEmergency());
    }
}
