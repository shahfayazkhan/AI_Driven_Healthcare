package com.healthcare.triage.domain.entity;

import com.healthcare.triage.domain.enums.SpecialtyType;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SpecialtyType specialty;

    private String hospitalOrClinic;

    private String roomNumber;

    private Double rating;

    private Integer yearsOfExperience;

    private String bio;

    private String avatarUrl;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DoctorSlot> availableSlots = new ArrayList<>();

    public Doctor() {}

    public Doctor(Long id, String name, SpecialtyType specialty, String hospitalOrClinic, String roomNumber, Double rating, Integer yearsOfExperience, String bio, String avatarUrl, List<DoctorSlot> availableSlots) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.hospitalOrClinic = hospitalOrClinic;
        this.roomNumber = roomNumber;
        this.rating = rating;
        this.yearsOfExperience = yearsOfExperience;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.availableSlots = availableSlots != null ? availableSlots : new ArrayList<>();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public SpecialtyType getSpecialty() { return specialty; }
    public void setSpecialty(SpecialtyType specialty) { this.specialty = specialty; }

    public String getHospitalOrClinic() { return hospitalOrClinic; }
    public void setHospitalOrClinic(String hospitalOrClinic) { this.hospitalOrClinic = hospitalOrClinic; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public List<DoctorSlot> getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(List<DoctorSlot> availableSlots) { this.availableSlots = availableSlots; }

    public static DoctorBuilder builder() { return new DoctorBuilder(); }

    public static class DoctorBuilder {
        private Long id;
        private String name;
        private SpecialtyType specialty;
        private String hospitalOrClinic;
        private String roomNumber;
        private Double rating;
        private Integer yearsOfExperience;
        private String bio;
        private String avatarUrl;
        private List<DoctorSlot> availableSlots = new ArrayList<>();

        public DoctorBuilder id(Long id) { this.id = id; return this; }
        public DoctorBuilder name(String name) { this.name = name; return this; }
        public DoctorBuilder specialty(SpecialtyType specialty) { this.specialty = specialty; return this; }
        public DoctorBuilder hospitalOrClinic(String hospitalOrClinic) { this.hospitalOrClinic = hospitalOrClinic; return this; }
        public DoctorBuilder roomNumber(String roomNumber) { this.roomNumber = roomNumber; return this; }
        public DoctorBuilder rating(Double rating) { this.rating = rating; return this; }
        public DoctorBuilder yearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; return this; }
        public DoctorBuilder bio(String bio) { this.bio = bio; return this; }
        public DoctorBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public DoctorBuilder availableSlots(List<DoctorSlot> availableSlots) { this.availableSlots = availableSlots; return this; }

        public Doctor build() {
            return new Doctor(id, name, specialty, hospitalOrClinic, roomNumber, rating, yearsOfExperience, bio, avatarUrl, availableSlots);
        }
    }
}
