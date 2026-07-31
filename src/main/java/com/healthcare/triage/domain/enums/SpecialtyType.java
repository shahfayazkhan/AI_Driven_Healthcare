package com.healthcare.triage.domain.enums;

public enum SpecialtyType {
    GENERAL_PRACTITIONER("General Practitioner", "Primary care for general health assessments, flu, fatigue, mild symptoms"),
    CARDIOLOGY("Cardiologist", "Heart, chest pain, palpitations, cardiovascular diseases"),
    NEUROLOGY("Neurologist", "Brain, severe headaches, migraines, nerve disorders, numbness"),
    DERMATOLOGY("Dermatologist", "Skin rashes, lesions, allergic skin reactions"),
    ORTHOPEDICS("Orthopedist", "Bones, joints, acute musculoskeletal injuries, severe back pain"),
    PULMONOLOGY("Pulmonologist", "Lungs, asthma, chronic cough, respiratory distress"),
    PEDIATRICS("Pediatrician", "Specialized child and adolescent care"),
    PSYCHIATRY("Psychiatrist", "Mental health, anxiety, depression, severe panic attacks");

    private final String displayName;
    private final String scope;

    SpecialtyType(String displayName, String scope) {
        this.displayName = displayName;
        this.scope = scope;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getScope() {
        return scope;
    }
}
