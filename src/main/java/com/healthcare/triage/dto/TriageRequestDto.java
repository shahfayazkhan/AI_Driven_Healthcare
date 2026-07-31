package com.healthcare.triage.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class TriageRequestDto {

    private Long patientId;
    private String patientName;
    private Integer age;
    private String gender;

    @NotBlank(message = "Symptoms description is required")
    private String symptoms;

    private String duration;

    @Min(1)
    @Max(10)
    private Integer painScore;

    private String additionalNotes;
    private Boolean autoBookAppointment;

    public TriageRequestDto() {}

    public TriageRequestDto(Long patientId, String patientName, Integer age, String gender, String symptoms, String duration, Integer painScore, String additionalNotes, Boolean autoBookAppointment) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.symptoms = symptoms;
        this.duration = duration;
        this.painScore = painScore;
        this.additionalNotes = additionalNotes;
        this.autoBookAppointment = autoBookAppointment;
    }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public Integer getPainScore() { return painScore; }
    public void setPainScore(Integer painScore) { this.painScore = painScore; }

    public String getAdditionalNotes() { return additionalNotes; }
    public void setAdditionalNotes(String additionalNotes) { this.additionalNotes = additionalNotes; }

    public Boolean getAutoBookAppointment() { return autoBookAppointment; }
    public void setAutoBookAppointment(Boolean autoBookAppointment) { this.autoBookAppointment = autoBookAppointment; }

    public static TriageRequestDtoBuilder builder() { return new TriageRequestDtoBuilder(); }

    public static class TriageRequestDtoBuilder {
        private Long patientId;
        private String patientName;
        private Integer age;
        private String gender;
        private String symptoms;
        private String duration;
        private Integer painScore;
        private String additionalNotes;
        private Boolean autoBookAppointment;

        public TriageRequestDtoBuilder patientId(Long patientId) { this.patientId = patientId; return this; }
        public TriageRequestDtoBuilder patientName(String patientName) { this.patientName = patientName; return this; }
        public TriageRequestDtoBuilder age(Integer age) { this.age = age; return this; }
        public TriageRequestDtoBuilder gender(String gender) { this.gender = gender; return this; }
        public TriageRequestDtoBuilder symptoms(String symptoms) { this.symptoms = symptoms; return this; }
        public TriageRequestDtoBuilder duration(String duration) { this.duration = duration; return this; }
        public TriageRequestDtoBuilder painScore(Integer painScore) { this.painScore = painScore; return this; }
        public TriageRequestDtoBuilder additionalNotes(String additionalNotes) { this.additionalNotes = additionalNotes; return this; }
        public TriageRequestDtoBuilder autoBookAppointment(Boolean autoBookAppointment) { this.autoBookAppointment = autoBookAppointment; return this; }

        public TriageRequestDto build() {
            return new TriageRequestDto(patientId, patientName, age, gender, symptoms, duration, painScore, additionalNotes, autoBookAppointment);
        }
    }
}
