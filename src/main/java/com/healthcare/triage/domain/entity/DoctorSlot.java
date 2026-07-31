package com.healthcare.triage.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "doctor_slots")
public class DoctorSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false)
    private Boolean isBooked;

    public DoctorSlot() {}

    public DoctorSlot(Long id, Doctor doctor, LocalDateTime startTime, LocalDateTime endTime, Boolean isBooked) {
        this.id = id;
        this.doctor = doctor;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = isBooked != null ? isBooked : false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public Boolean getIsBooked() { return isBooked; }
    public void setIsBooked(Boolean isBooked) { this.isBooked = isBooked; }

    public static DoctorSlotBuilder builder() { return new DoctorSlotBuilder(); }

    public static class DoctorSlotBuilder {
        private Long id;
        private Doctor doctor;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private Boolean isBooked = false;

        public DoctorSlotBuilder id(Long id) { this.id = id; return this; }
        public DoctorSlotBuilder doctor(Doctor doctor) { this.doctor = doctor; return this; }
        public DoctorSlotBuilder startTime(LocalDateTime startTime) { this.startTime = startTime; return this; }
        public DoctorSlotBuilder endTime(LocalDateTime endTime) { this.endTime = endTime; return this; }
        public DoctorSlotBuilder isBooked(Boolean isBooked) { this.isBooked = isBooked; return this; }

        public DoctorSlot build() {
            return new DoctorSlot(id, doctor, startTime, endTime, isBooked);
        }
    }
}
