package com.healthcare.triage.domain.entity;

import com.healthcare.triage.domain.enums.SeverityLevel;
import com.healthcare.triage.domain.enums.SpecialtyType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "triage_assessments")
public class TriageAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String reportedSymptoms;

    private String symptomDuration;

    private Integer reportedPainScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeverityLevel severity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SpecialtyType recommendedSpecialty;

    @Column(columnDefinition = "TEXT")
    private String potentialConditions;

    @Column(columnDefinition = "TEXT")
    private String aiAnalysisSummary;

    @Column(columnDefinition = "TEXT")
    private String homeCareAdvice;

    private Boolean isEmergencyAlertTriggered;

    private LocalDateTime createdAt;

    public TriageAssessment() {}

    public TriageAssessment(Long id, Patient patient, String reportedSymptoms, String symptomDuration, Integer reportedPainScore, SeverityLevel severity, SpecialtyType recommendedSpecialty, String potentialConditions, String aiAnalysisSummary, String homeCareAdvice, Boolean isEmergencyAlertTriggered, LocalDateTime createdAt) {
        this.id = id;
        this.patient = patient;
        this.reportedSymptoms = reportedSymptoms;
        this.symptomDuration = symptomDuration;
        this.reportedPainScore = reportedPainScore;
        this.severity = severity;
        this.recommendedSpecialty = recommendedSpecialty;
        this.potentialConditions = potentialConditions;
        this.aiAnalysisSummary = aiAnalysisSummary;
        this.homeCareAdvice = homeCareAdvice;
        this.isEmergencyAlertTriggered = isEmergencyAlertTriggered;
        this.createdAt = createdAt;
    }

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public String getReportedSymptoms() { return reportedSymptoms; }
    public void setReportedSymptoms(String reportedSymptoms) { this.reportedSymptoms = reportedSymptoms; }

    public String getSymptomDuration() { return symptomDuration; }
    public void setSymptomDuration(String symptomDuration) { this.symptomDuration = symptomDuration; }

    public Integer getReportedPainScore() { return reportedPainScore; }
    public void setReportedPainScore(Integer reportedPainScore) { this.reportedPainScore = reportedPainScore; }

    public SeverityLevel getSeverity() { return severity; }
    public void setSeverity(SeverityLevel severity) { this.severity = severity; }

    public SpecialtyType getRecommendedSpecialty() { return recommendedSpecialty; }
    public void setRecommendedSpecialty(SpecialtyType recommendedSpecialty) { this.recommendedSpecialty = recommendedSpecialty; }

    public String getPotentialConditions() { return potentialConditions; }
    public void setPotentialConditions(String potentialConditions) { this.potentialConditions = potentialConditions; }

    public String getAiAnalysisSummary() { return aiAnalysisSummary; }
    public void setAiAnalysisSummary(String aiAnalysisSummary) { this.aiAnalysisSummary = aiAnalysisSummary; }

    public String getHomeCareAdvice() { return homeCareAdvice; }
    public void setHomeCareAdvice(String homeCareAdvice) { this.homeCareAdvice = homeCareAdvice; }

    public Boolean getIsEmergencyAlertTriggered() { return isEmergencyAlertTriggered; }
    public void setIsEmergencyAlertTriggered(Boolean isEmergencyAlertTriggered) { this.isEmergencyAlertTriggered = isEmergencyAlertTriggered; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static TriageAssessmentBuilder builder() { return new TriageAssessmentBuilder(); }

    public static class TriageAssessmentBuilder {
        private Long id;
        private Patient patient;
        private String reportedSymptoms;
        private String symptomDuration;
        private Integer reportedPainScore;
        private SeverityLevel severity;
        private SpecialtyType recommendedSpecialty;
        private String potentialConditions;
        private String aiAnalysisSummary;
        private String homeCareAdvice;
        private Boolean isEmergencyAlertTriggered;
        private LocalDateTime createdAt;

        public TriageAssessmentBuilder id(Long id) { this.id = id; return this; }
        public TriageAssessmentBuilder patient(Patient patient) { this.patient = patient; return this; }
        public TriageAssessmentBuilder reportedSymptoms(String reportedSymptoms) { this.reportedSymptoms = reportedSymptoms; return this; }
        public TriageAssessmentBuilder symptomDuration(String symptomDuration) { this.symptomDuration = symptomDuration; return this; }
        public TriageAssessmentBuilder reportedPainScore(Integer reportedPainScore) { this.reportedPainScore = reportedPainScore; return this; }
        public TriageAssessmentBuilder severity(SeverityLevel severity) { this.severity = severity; return this; }
        public TriageAssessmentBuilder recommendedSpecialty(SpecialtyType recommendedSpecialty) { this.recommendedSpecialty = recommendedSpecialty; return this; }
        public TriageAssessmentBuilder potentialConditions(String potentialConditions) { this.potentialConditions = potentialConditions; return this; }
        public TriageAssessmentBuilder aiAnalysisSummary(String aiAnalysisSummary) { this.aiAnalysisSummary = aiAnalysisSummary; return this; }
        public TriageAssessmentBuilder homeCareAdvice(String homeCareAdvice) { this.homeCareAdvice = homeCareAdvice; return this; }
        public TriageAssessmentBuilder isEmergencyAlertTriggered(Boolean isEmergencyAlertTriggered) { this.isEmergencyAlertTriggered = isEmergencyAlertTriggered; return this; }
        public TriageAssessmentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public TriageAssessment build() {
            return new TriageAssessment(id, patient, reportedSymptoms, symptomDuration, reportedPainScore, severity, recommendedSpecialty, potentialConditions, aiAnalysisSummary, homeCareAdvice, isEmergencyAlertTriggered, createdAt);
        }
    }
}
