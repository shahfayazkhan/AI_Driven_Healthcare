package com.healthcare.triage.domain.enums;

public enum SeverityLevel {
    EMERGENCY("Critical condition requiring immediate emergency room attention or 911"),
    URGENT("Serious condition requiring specialist consultation within 24-48 hours"),
    ROUTINE("Non-urgent condition suitable for standard outpatient consultation"),
    MILD("Minor symptom manageable with self-care and optional follow-up");

    private final String description;

    SeverityLevel(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
