package com.healthcare.triage.repository;

import com.healthcare.triage.domain.entity.Doctor;
import com.healthcare.triage.domain.enums.SpecialtyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findBySpecialty(SpecialtyType specialty);
}
