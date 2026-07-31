package com.healthcare.triage.dto;

import com.healthcare.triage.domain.enums.SpecialtyType;
import java.util.List;

public class DoctorDto {

    private Long doctorId;
    private String name;
    private SpecialtyType specialty;
    private String specialtyDisplayName;
    private String hospitalOrClinic;
    private String roomNumber;
    private Double rating;
    private Integer yearsOfExperience;
    private String bio;
    private String avatarUrl;
    private List<DoctorSlotDto> availableSlots;

    public DoctorDto() {}

    public DoctorDto(Long doctorId, String name, SpecialtyType specialty, String specialtyDisplayName, String hospitalOrClinic, String roomNumber, Double rating, Integer yearsOfExperience, String bio, String avatarUrl, List<DoctorSlotDto> availableSlots) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.specialtyDisplayName = specialtyDisplayName;
        this.hospitalOrClinic = hospitalOrClinic;
        this.roomNumber = roomNumber;
        this.rating = rating;
        this.yearsOfExperience = yearsOfExperience;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.availableSlots = availableSlots;
    }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public SpecialtyType getSpecialty() { return specialty; }
    public void setSpecialty(SpecialtyType specialty) { this.specialty = specialty; }

    public String getSpecialtyDisplayName() { return specialtyDisplayName; }
    public void setSpecialtyDisplayName(String specialtyDisplayName) { this.specialtyDisplayName = specialtyDisplayName; }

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

    public List<DoctorSlotDto> getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(List<DoctorSlotDto> availableSlots) { this.availableSlots = availableSlots; }

    public static DoctorDtoBuilder builder() { return new DoctorDtoBuilder(); }

    public static class DoctorDtoBuilder {
        private Long doctorId;
        private String name;
        private SpecialtyType specialty;
        private String specialtyDisplayName;
        private String hospitalOrClinic;
        private String roomNumber;
        private Double rating;
        private Integer yearsOfExperience;
        private String bio;
        private String avatarUrl;
        private List<DoctorSlotDto> availableSlots;

        public DoctorDtoBuilder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public DoctorDtoBuilder name(String name) { this.name = name; return this; }
        public DoctorDtoBuilder specialty(SpecialtyType specialty) { this.specialty = specialty; return this; }
        public DoctorDtoBuilder specialtyDisplayName(String specialtyDisplayName) { this.specialtyDisplayName = specialtyDisplayName; return this; }
        public DoctorDtoBuilder hospitalOrClinic(String hospitalOrClinic) { this.hospitalOrClinic = hospitalOrClinic; return this; }
        public DoctorDtoBuilder roomNumber(String roomNumber) { this.roomNumber = roomNumber; return this; }
        public DoctorDtoBuilder rating(Double rating) { this.rating = rating; return this; }
        public DoctorDtoBuilder yearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; return this; }
        public DoctorDtoBuilder bio(String bio) { this.bio = bio; return this; }
        public DoctorDtoBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public DoctorDtoBuilder availableSlots(List<DoctorSlotDto> availableSlots) { this.availableSlots = availableSlots; return this; }

        public DoctorDto build() {
            return new DoctorDto(doctorId, name, specialty, specialtyDisplayName, hospitalOrClinic, roomNumber, rating, yearsOfExperience, bio, avatarUrl, availableSlots);
        }
    }
}
