package com.healthcare.triage.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phoneNumber;

    private String telegramChatId;

    private Integer age;

    private String gender;

    private String medicalHistorySummary;

    private LocalDateTime createdAt;

    public Patient() {}

    public Patient(Long id, String fullName, String email, String phoneNumber, String telegramChatId, Integer age, String gender, String medicalHistorySummary, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.telegramChatId = telegramChatId;
        this.age = age;
        this.gender = gender;
        this.medicalHistorySummary = medicalHistorySummary;
        this.createdAt = createdAt;
    }

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getTelegramChatId() { return telegramChatId; }
    public void setTelegramChatId(String telegramChatId) { this.telegramChatId = telegramChatId; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMedicalHistorySummary() { return medicalHistorySummary; }
    public void setMedicalHistorySummary(String medicalHistorySummary) { this.medicalHistorySummary = medicalHistorySummary; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static PatientBuilder builder() { return new PatientBuilder(); }

    public static class PatientBuilder {
        private Long id;
        private String fullName;
        private String email;
        private String phoneNumber;
        private String telegramChatId;
        private Integer age;
        private String gender;
        private String medicalHistorySummary;
        private LocalDateTime createdAt;

        public PatientBuilder id(Long id) { this.id = id; return this; }
        public PatientBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public PatientBuilder email(String email) { this.email = email; return this; }
        public PatientBuilder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public PatientBuilder telegramChatId(String telegramChatId) { this.telegramChatId = telegramChatId; return this; }
        public PatientBuilder age(Integer age) { this.age = age; return this; }
        public PatientBuilder gender(String gender) { this.gender = gender; return this; }
        public PatientBuilder medicalHistorySummary(String summary) { this.medicalHistorySummary = summary; return this; }
        public PatientBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Patient build() {
            return new Patient(id, fullName, email, phoneNumber, telegramChatId, age, gender, medicalHistorySummary, createdAt);
        }
    }
}
