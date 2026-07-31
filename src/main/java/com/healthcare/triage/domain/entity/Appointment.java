package com.healthcare.triage.domain.entity;

import com.healthcare.triage.domain.enums.AppointmentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slot_id", nullable = false)
    private DoctorSlot slot;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "triage_assessment_id")
    private TriageAssessment triageAssessment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    private String notes;

    private Boolean telegramReminderSent;

    private LocalDateTime createdAt;

    public Appointment() {}

    public Appointment(Long id, Patient patient, Doctor doctor, DoctorSlot slot, TriageAssessment triageAssessment, AppointmentStatus status, String notes, Boolean telegramReminderSent, LocalDateTime createdAt) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.slot = slot;
        this.triageAssessment = triageAssessment;
        this.status = status;
        this.notes = notes;
        this.telegramReminderSent = telegramReminderSent != null ? telegramReminderSent : false;
        this.createdAt = createdAt;
    }

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.telegramReminderSent == null) {
            this.telegramReminderSent = false;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public DoctorSlot getSlot() { return slot; }
    public void setSlot(DoctorSlot slot) { this.slot = slot; }

    public TriageAssessment getTriageAssessment() { return triageAssessment; }
    public void setTriageAssessment(TriageAssessment triageAssessment) { this.triageAssessment = triageAssessment; }

    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Boolean getTelegramReminderSent() { return telegramReminderSent; }
    public void setTelegramReminderSent(Boolean telegramReminderSent) { this.telegramReminderSent = telegramReminderSent; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static AppointmentBuilder builder() { return new AppointmentBuilder(); }

    public static class AppointmentBuilder {
        private Long id;
        private Patient patient;
        private Doctor doctor;
        private DoctorSlot slot;
        private TriageAssessment triageAssessment;
        private AppointmentStatus status;
        private String notes;
        private Boolean telegramReminderSent = false;
        private LocalDateTime createdAt;

        public AppointmentBuilder id(Long id) { this.id = id; return this; }
        public AppointmentBuilder patient(Patient patient) { this.patient = patient; return this; }
        public AppointmentBuilder doctor(Doctor doctor) { this.doctor = doctor; return this; }
        public AppointmentBuilder slot(DoctorSlot slot) { this.slot = slot; return this; }
        public AppointmentBuilder triageAssessment(TriageAssessment triageAssessment) { this.triageAssessment = triageAssessment; return this; }
        public AppointmentBuilder status(AppointmentStatus status) { this.status = status; return this; }
        public AppointmentBuilder notes(String notes) { this.notes = notes; return this; }
        public AppointmentBuilder telegramReminderSent(Boolean telegramReminderSent) { this.telegramReminderSent = telegramReminderSent; return this; }
        public AppointmentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Appointment build() {
            return new Appointment(id, patient, doctor, slot, triageAssessment, status, notes, telegramReminderSent, createdAt);
        }
    }
}
