package com.healthcare.triage.repository;

import com.healthcare.triage.domain.entity.DoctorSlot;
import com.healthcare.triage.domain.enums.SpecialtyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DoctorSlotRepository extends JpaRepository<DoctorSlot, Long> {

    List<DoctorSlot> findByDoctorIdAndIsBookedFalseAndStartTimeAfterOrderByStartTimeAsc(Long doctorId, LocalDateTime now);

    @Query("SELECT s FROM DoctorSlot s WHERE s.doctor.specialty = :specialty AND s.isBooked = false AND s.startTime > :now ORDER BY s.startTime ASC")
    List<DoctorSlot> findAvailableSlotsBySpecialty(@Param("specialty") SpecialtyType specialty, @Param("now") LocalDateTime now);
}
