package com.healthcare.triage.service;

import com.healthcare.triage.domain.entity.Appointment;
import com.healthcare.triage.domain.entity.TriageAssessment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Service
public class TelegramNotificationService {

    private static final Logger log = LoggerFactory.getLogger(TelegramNotificationService.class);

    @Value("${healthcare.telegram.bot-token:8123456789:AAFxExampleDemoTokenForHealthcareTriageBot}")
    private String botToken;

    @Value("${healthcare.telegram.chat-id:123456789}")
    private String defaultChatId;

    @Value("${healthcare.telegram.enabled:true}")
    private Boolean telegramEnabled;

    private final RestTemplate restTemplate = new RestTemplate();

    public boolean sendAppointmentConfirmation(Appointment appointment, String overrideChatId) {
        String targetChatId = (overrideChatId != null && !overrideChatId.isBlank()) ? overrideChatId : defaultChatId;
        
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' hh:mm a");
        String formattedDate = appointment.getSlot().getStartTime().format(timeFormatter);

        StringBuilder message = new StringBuilder();
        message.append("🏥 *HEALTHCARE TRIAGE & BOOKING CONFIRMATION*\n");
        message.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        message.append("👤 *Patient:* ").append(appointment.getPatient().getFullName()).append("\n");
        message.append("👨‍⚕️ *Doctor:* ").append(appointment.getDoctor().getName()).append("\n");
        message.append("🩺 *Specialty:* ").append(appointment.getDoctor().getSpecialty().getDisplayName()).append("\n");
        message.append("📅 *Appointment Time:* ").append(formattedDate).append("\n");
        message.append("📍 *Location:* ").append(appointment.getDoctor().getHospitalOrClinic()).append(", Room ").append(appointment.getDoctor().getRoomNumber()).append("\n");
        message.append("🔖 *Status:* ").append(appointment.getStatus()).append("\n\n");
        
        if (appointment.getTriageAssessment() != null) {
            message.append("🚨 *AI Severity Rating:* ").append(appointment.getTriageAssessment().getSeverity()).append("\n");
        }
        message.append("\n⚠️ *Reminder:* Please arrive 15 minutes before your scheduled appointment time.");

        return sendMessage(targetChatId, message.toString());
    }

    public boolean sendEmergencyAlert(TriageAssessment assessment, String patientName, String overrideChatId) {
        String targetChatId = (overrideChatId != null && !overrideChatId.isBlank()) ? overrideChatId : defaultChatId;

        StringBuilder message = new StringBuilder();
        message.append("🚨 *CRITICAL MEDICAL TRIAGE ALERT* 🚨\n");
        message.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        message.append("⚠️ *HIGH SEVERITY DETECTED:* ").append(assessment.getSeverity()).append("\n");
        message.append("👤 *Patient:* ").append(patientName != null ? patientName : "Anonymous Patient").append("\n");
        message.append("📋 *Symptoms:* ").append(assessment.getReportedSymptoms()).append("\n\n");
        message.append("💡 *AI Action Recommendation:*\n").append(assessment.getHomeCareAdvice()).append("\n\n");
        message.append("🆘 *Emergency Guidance:* If experiencing life-threatening distress, call 911 or visit the nearest ER immediately.");

        return sendMessage(targetChatId, message.toString());
    }

    public boolean sendCustomReminder(String chatId, String customMessage) {
        String targetChatId = (chatId != null && !chatId.isBlank()) ? chatId : defaultChatId;
        return sendMessage(targetChatId, customMessage);
    }

    private boolean sendMessage(String chatId, String text) {
        if (!telegramEnabled) {
            log.info("Telegram notifications are disabled in application configuration.");
            return false;
        }

        try {
            String url = "https://api.telegram.org/bot" + botToken + "/sendMessage";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();
            body.put("chat_id", chatId);
            body.put("text", text);
            body.put("parse_mode", "Markdown");

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
            log.info("Sending Telegram notification to chatId: {}", chatId);
            
            restTemplate.postForEntity(url, request, String.class);
            log.info("Telegram notification sent successfully to chatId: {}", chatId);
            return true;
        } catch (Exception e) {
            log.warn("Failed to dispatch Telegram notification (bot token or network may be unconfigured): {}", e.getMessage());
            return false;
        }
    }
}
