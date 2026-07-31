package com.healthcare.triage.dto;

import com.healthcare.triage.domain.enums.AppointmentStatus;
import com.healthcare.triage.domain.enums.SpecialtyType;

import java.time.LocalDateTime;

public class AppointmentResponseDto {

    private Long appointmentId;
    private Long patientId;
    private String patientName;
    private Long doctorId;
    private String doctorName;
    private SpecialtyType doctorSpecialty;
    private String doctorSpecialtyName;
    private String hospitalOrClinic;
    private String roomNumber;
    private LocalDateTime appointmentStartTime;
    private LocalDateTime appointmentEndTime;
    private AppointmentStatus status;
    private String notes;
    private Boolean telegramReminderSent;
    private LocalDateTime bookingTime;

    public AppointmentResponseDto() {}

    public AppointmentResponseDto(Long appointmentId, Long patientId, String patientName, Long doctorId, String doctorName, SpecialtyType doctorSpecialty, String doctorSpecialtyName, String hospitalOrClinic, String roomNumber, LocalDateTime appointmentStartTime, LocalDateTime appointmentEndTime, AppointmentStatus status, String notes, Boolean telegramReminderSent, LocalDateTime bookingTime) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.doctorSpecialty = doctorSpecialty;
        this.doctorSpecialtyName = doctorSpecialtyName;
        this.hospitalOrClinic = hospitalOrClinic;
        this.roomNumber = roomNumber;
        this.appointmentStartTime = appointmentStartTime;
        this.appointmentEndTime = appointmentEndTime;
        this.status = status;
        this.notes = notes;
        this.telegramReminderSent = telegramReminderSent;
        this.bookingTime = bookingTime;
    }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public SpecialtyType getDoctorSpecialty() { return doctorSpecialty; }
    public void setDoctorSpecialty(SpecialtyType doctorSpecialty) { this.doctorSpecialty = doctorSpecialty; }

    public String getDoctorSpecialtyName() { return doctorSpecialtyName; }
    public void setDoctorSpecialtyName(String doctorSpecialtyName) { this.doctorSpecialtyName = doctorSpecialtyName; }

    public String getHospitalOrClinic() { return hospitalOrClinic; }
    public void setHospitalOrClinic(String hospitalOrClinic) { this.hospitalOrClinic = hospitalOrClinic; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public LocalDateTime getAppointmentStartTime() { return appointmentStartTime; }
    public void setAppointmentStartTime(LocalDateTime appointmentStartTime) { this.appointmentStartTime = appointmentStartTime; }

    public LocalDateTime getAppointmentEndTime() { return appointmentEndTime; }
    public void setAppointmentEndTime(LocalDateTime appointmentEndTime) { this.appointmentEndTime = appointmentEndTime; }

    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Boolean getTelegramReminderSent() { return telegramReminderSent; }
    public void setTelegramReminderSent(Boolean telegramReminderSent) { this.telegramReminderSent = telegramReminderSent; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public static AppointmentResponseDtoBuilder builder() { return new AppointmentResponseDtoBuilder(); }

    public static class AppointmentResponseDtoBuilder {
        private Long appointmentId;
        private Long patientId;
        private String patientName;
        private Long doctorId;
        private String doctorName;
        private SpecialtyType doctorSpecialty;
        private String doctorSpecialtyName;
        private String hospitalOrClinic;
        private String roomNumber;
        private LocalDateTime appointmentStartTime;
        private LocalDateTime appointmentEndTime;
        private AppointmentStatus status;
        private String notes;
        private Boolean telegramReminderSent;
        private LocalDateTime bookingTime;

        public AppointmentResponseDtoBuilder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }
        public AppointmentResponseDtoBuilder patientId(Long patientId) { this.patientId = patientId; return this; }
        public AppointmentResponseDtoBuilder patientName(String patientName) { this.patientName = patientName; return this; }
        public AppointmentResponseDtoBuilder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public AppointmentResponseDtoBuilder doctorName(String doctorName) { this.doctorName = doctorName; return this; }
        public AppointmentResponseDtoBuilder doctorSpecialty(SpecialtyType doctorSpecialty) { this.doctorSpecialty = doctorSpecialty; return this; }
        public AppointmentResponseDtoBuilder doctorSpecialtyName(String doctorSpecialtyName) { this.doctorSpecialtyName = doctorSpecialtyName; return this; }
        public AppointmentResponseDtoBuilder hospitalOrClinic(String hospitalOrClinic) { this.hospitalOrClinic = hospitalOrClinic; return this; }
        public AppointmentResponseDtoBuilder roomNumber(String roomNumber) { this.roomNumber = roomNumber; return this; }
        public AppointmentResponseDtoBuilder appointmentStartTime(LocalDateTime appointmentStartTime) { this.appointmentStartTime = appointmentStartTime; return this; }
        public AppointmentResponseDtoBuilder appointmentEndTime(LocalDateTime appointmentEndTime) { this.appointmentEndTime = appointmentEndTime; return this; }
        public AppointmentResponseDtoBuilder status(AppointmentStatus status) { this.status = status; return this; }
        public AppointmentResponseDtoBuilder notes(String notes) { this.notes = notes; return this; }
        public AppointmentResponseDtoBuilder telegramReminderSent(Boolean telegramReminderSent) { this.telegramReminderSent = telegramReminderSent; return this; }
        public AppointmentResponseDtoBuilder bookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; return this; }

        public AppointmentResponseDto build() {
            return new AppointmentResponseDto(appointmentId, patientId, patientName, doctorId, doctorName, doctorSpecialty, doctorSpecialtyName, hospitalOrClinic, roomNumber, appointmentStartTime, appointmentEndTime, status, notes, telegramReminderSent, bookingTime);
        }
    }
}
