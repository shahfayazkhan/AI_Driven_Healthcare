package com.healthcare.triage.repository;

import com.healthcare.triage.domain.entity.TriageAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TriageAssessmentRepository extends JpaRepository<TriageAssessment, Long> {
    List<TriageAssessment> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
