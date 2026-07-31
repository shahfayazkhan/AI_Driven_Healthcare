package com.healthcare.triage.dto;

import com.healthcare.triage.domain.enums.SeverityLevel;
import com.healthcare.triage.domain.enums.SpecialtyType;

import java.time.LocalDateTime;
import java.util.List;

public class TriageResponseDto {

    private Long assessmentId;
    private SeverityLevel severityLevel;
    private String severityDescription;
    private SpecialtyType recommendedSpecialty;
    private String recommendedSpecialtyName;
    private List<String> potentialConditions;
    private String aiAnalysisSummary;
    private String homeCareAdvice;
    private Boolean isEmergency;
    private String emergencyActionMessage;
    private LocalDateTime assessmentTime;
    private AppointmentResponseDto autoBookedAppointment;
    private List<DoctorDto> availableSpecialists;

    public TriageResponseDto() {}

    public TriageResponseDto(Long assessmentId, SeverityLevel severityLevel, String severityDescription, SpecialtyType recommendedSpecialty, String recommendedSpecialtyName, List<String> potentialConditions, String aiAnalysisSummary, String homeCareAdvice, Boolean isEmergency, String emergencyActionMessage, LocalDateTime assessmentTime, AppointmentResponseDto autoBookedAppointment, List<DoctorDto> availableSpecialists) {
        this.assessmentId = assessmentId;
        this.severityLevel = severityLevel;
        this.severityDescription = severityDescription;
        this.recommendedSpecialty = recommendedSpecialty;
        this.recommendedSpecialtyName = recommendedSpecialtyName;
        this.potentialConditions = potentialConditions;
        this.aiAnalysisSummary = aiAnalysisSummary;
        this.homeCareAdvice = homeCareAdvice;
        this.isEmergency = isEmergency;
        this.emergencyActionMessage = emergencyActionMessage;
        this.assessmentTime = assessmentTime;
        this.autoBookedAppointment = autoBookedAppointment;
        this.availableSpecialists = availableSpecialists;
    }

    public Long getAssessmentId() { return assessmentId; }
    public void setAssessmentId(Long assessmentId) { this.assessmentId = assessmentId; }

    public SeverityLevel getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(SeverityLevel severityLevel) { this.severityLevel = severityLevel; }

    public String getSeverityDescription() { return severityDescription; }
    public void setSeverityDescription(String severityDescription) { this.severityDescription = severityDescription; }

    public SpecialtyType getRecommendedSpecialty() { return recommendedSpecialty; }
    public void setRecommendedSpecialty(SpecialtyType recommendedSpecialty) { this.recommendedSpecialty = recommendedSpecialty; }

    public String getRecommendedSpecialtyName() { return recommendedSpecialtyName; }
    public void setRecommendedSpecialtyName(String recommendedSpecialtyName) { this.recommendedSpecialtyName = recommendedSpecialtyName; }

    public List<String> getPotentialConditions() { return potentialConditions; }
    public void setPotentialConditions(List<String> potentialConditions) { this.potentialConditions = potentialConditions; }

    public String getAiAnalysisSummary() { return aiAnalysisSummary; }
    public void setAiAnalysisSummary(String aiAnalysisSummary) { this.aiAnalysisSummary = aiAnalysisSummary; }

    public String getHomeCareAdvice() { return homeCareAdvice; }
    public void setHomeCareAdvice(String homeCareAdvice) { this.homeCareAdvice = homeCareAdvice; }

    public Boolean getIsEmergency() { return isEmergency; }
    public void setIsEmergency(Boolean isEmergency) { this.isEmergency = isEmergency; }

    public String getEmergencyActionMessage() { return emergencyActionMessage; }
    public void setEmergencyActionMessage(String emergencyActionMessage) { this.emergencyActionMessage = emergencyActionMessage; }

    public LocalDateTime getAssessmentTime() { return assessmentTime; }
    public void setAssessmentTime(LocalDateTime assessmentTime) { this.assessmentTime = assessmentTime; }

    public AppointmentResponseDto getAutoBookedAppointment() { return autoBookedAppointment; }
    public void setAutoBookedAppointment(AppointmentResponseDto autoBookedAppointment) { this.autoBookedAppointment = autoBookedAppointment; }

    public List<DoctorDto> getAvailableSpecialists() { return availableSpecialists; }
    public void setAvailableSpecialists(List<DoctorDto> availableSpecialists) { this.availableSpecialists = availableSpecialists; }

    public static TriageResponseDtoBuilder builder() { return new TriageResponseDtoBuilder(); }

    public static class TriageResponseDtoBuilder {
        private Long assessmentId;
        private SeverityLevel severityLevel;
        private String severityDescription;
        private SpecialtyType recommendedSpecialty;
        private String recommendedSpecialtyName;
        private List<String> potentialConditions;
        private String aiAnalysisSummary;
        private String homeCareAdvice;
        private Boolean isEmergency;
        private String emergencyActionMessage;
        private LocalDateTime assessmentTime;
        private AppointmentResponseDto autoBookedAppointment;
        private List<DoctorDto> availableSpecialists;

        public TriageResponseDtoBuilder assessmentId(Long assessmentId) { this.assessmentId = assessmentId; return this; }
        public TriageResponseDtoBuilder severityLevel(SeverityLevel severityLevel) { this.severityLevel = severityLevel; return this; }
        public TriageResponseDtoBuilder severityDescription(String severityDescription) { this.severityDescription = severityDescription; return this; }
        public TriageResponseDtoBuilder recommendedSpecialty(SpecialtyType recommendedSpecialty) { this.recommendedSpecialty = recommendedSpecialty; return this; }
        public TriageResponseDtoBuilder recommendedSpecialtyName(String recommendedSpecialtyName) { this.recommendedSpecialtyName = recommendedSpecialtyName; return this; }
        public TriageResponseDtoBuilder potentialConditions(List<String> potentialConditions) { this.potentialConditions = potentialConditions; return this; }
        public TriageResponseDtoBuilder aiAnalysisSummary(String aiAnalysisSummary) { this.aiAnalysisSummary = aiAnalysisSummary; return this; }
        public TriageResponseDtoBuilder homeCareAdvice(String homeCareAdvice) { this.homeCareAdvice = homeCareAdvice; return this; }
        public TriageResponseDtoBuilder isEmergency(Boolean isEmergency) { this.isEmergency = isEmergency; return this; }
        public TriageResponseDtoBuilder emergencyActionMessage(String emergencyActionMessage) { this.emergencyActionMessage = emergencyActionMessage; return this; }
        public TriageResponseDtoBuilder assessmentTime(LocalDateTime assessmentTime) { this.assessmentTime = assessmentTime; return this; }
        public TriageResponseDtoBuilder autoBookedAppointment(AppointmentResponseDto autoBookedAppointment) { this.autoBookedAppointment = autoBookedAppointment; return this; }
        public TriageResponseDtoBuilder availableSpecialists(List<DoctorDto> availableSpecialists) { this.availableSpecialists = availableSpecialists; return this; }

        public TriageResponseDto build() {
            return new TriageResponseDto(assessmentId, severityLevel, severityDescription, recommendedSpecialty, recommendedSpecialtyName, potentialConditions, aiAnalysisSummary, homeCareAdvice, isEmergency, emergencyActionMessage, assessmentTime, autoBookedAppointment, availableSpecialists);
        }
    }
}
