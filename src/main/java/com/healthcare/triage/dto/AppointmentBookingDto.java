package com.healthcare.triage.dto;

import jakarta.validation.constraints.NotNull;

public class AppointmentBookingDto {

    private Long patientId;
    private String patientName;
    private String patientEmail;
    private String patientPhone;
    private String telegramChatId;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Slot ID is required")
    private Long slotId;

    private Long triageAssessmentId;
    private String notes;
    private Boolean sendTelegramReminder;

    public AppointmentBookingDto() {}

    public AppointmentBookingDto(Long patientId, String patientName, String patientEmail, String patientPhone, String telegramChatId, Long doctorId, Long slotId, Long triageAssessmentId, String notes, Boolean sendTelegramReminder) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.patientEmail = patientEmail;
        this.patientPhone = patientPhone;
        this.telegramChatId = telegramChatId;
        this.doctorId = doctorId;
        this.slotId = slotId;
        this.triageAssessmentId = triageAssessmentId;
        this.notes = notes;
        this.sendTelegramReminder = sendTelegramReminder;
    }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getPatientEmail() { return patientEmail; }
    public void setPatientEmail(String patientEmail) { this.patientEmail = patientEmail; }

    public String getPatientPhone() { return patientPhone; }
    public void setPatientPhone(String patientPhone) { this.patientPhone = patientPhone; }

    public String getTelegramChatId() { return telegramChatId; }
    public void setTelegramChatId(String telegramChatId) { this.telegramChatId = telegramChatId; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public Long getTriageAssessmentId() { return triageAssessmentId; }
    public void setTriageAssessmentId(Long triageAssessmentId) { this.triageAssessmentId = triageAssessmentId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Boolean getSendTelegramReminder() { return sendTelegramReminder; }
    public void setSendTelegramReminder(Boolean sendTelegramReminder) { this.sendTelegramReminder = sendTelegramReminder; }

    public static AppointmentBookingDtoBuilder builder() { return new AppointmentBookingDtoBuilder(); }

    public static class AppointmentBookingDtoBuilder {
        private Long patientId;
        private String patientName;
        private String patientEmail;
        private String patientPhone;
        private String telegramChatId;
        private Long doctorId;
        private Long slotId;
        private Long triageAssessmentId;
        private String notes;
        private Boolean sendTelegramReminder;

        public AppointmentBookingDtoBuilder patientId(Long patientId) { this.patientId = patientId; return this; }
        public AppointmentBookingDtoBuilder patientName(String patientName) { this.patientName = patientName; return this; }
        public AppointmentBookingDtoBuilder patientEmail(String patientEmail) { this.patientEmail = patientEmail; return this; }
        public AppointmentBookingDtoBuilder patientPhone(String patientPhone) { this.patientPhone = patientPhone; return this; }
        public AppointmentBookingDtoBuilder telegramChatId(String telegramChatId) { this.telegramChatId = telegramChatId; return this; }
        public AppointmentBookingDtoBuilder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public AppointmentBookingDtoBuilder slotId(Long slotId) { this.slotId = slotId; return this; }
        public AppointmentBookingDtoBuilder triageAssessmentId(Long triageAssessmentId) { this.triageAssessmentId = triageAssessmentId; return this; }
        public AppointmentBookingDtoBuilder notes(String notes) { this.notes = notes; return this; }
        public AppointmentBookingDtoBuilder sendTelegramReminder(Boolean sendTelegramReminder) { this.sendTelegramReminder = sendTelegramReminder; return this; }

        public AppointmentBookingDto build() {
            return new AppointmentBookingDto(patientId, patientName, patientEmail, patientPhone, telegramChatId, doctorId, slotId, triageAssessmentId, notes, sendTelegramReminder);
        }
    }
}
