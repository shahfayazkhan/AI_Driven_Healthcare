package com.healthcare.triage.dto;

import java.time.LocalDateTime;

public class DoctorSlotDto {
    private Long slotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isBooked;
    private String formattedTime;

    public DoctorSlotDto() {}

    public DoctorSlotDto(Long slotId, LocalDateTime startTime, LocalDateTime endTime, Boolean isBooked, String formattedTime) {
        this.slotId = slotId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = isBooked;
        this.formattedTime = formattedTime;
    }

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public Boolean getIsBooked() { return isBooked; }
    public void setIsBooked(Boolean isBooked) { this.isBooked = isBooked; }

    public String getFormattedTime() { return formattedTime; }
    public void setFormattedTime(String formattedTime) { this.formattedTime = formattedTime; }

    public static DoctorSlotDtoBuilder builder() { return new DoctorSlotDtoBuilder(); }

    public static class DoctorSlotDtoBuilder {
        private Long slotId;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private Boolean isBooked;
        private String formattedTime;

        public DoctorSlotDtoBuilder slotId(Long slotId) { this.slotId = slotId; return this; }
        public DoctorSlotDtoBuilder startTime(LocalDateTime startTime) { this.startTime = startTime; return this; }
        public DoctorSlotDtoBuilder endTime(LocalDateTime endTime) { this.endTime = endTime; return this; }
        public DoctorSlotDtoBuilder isBooked(Boolean isBooked) { this.isBooked = isBooked; return this; }
        public DoctorSlotDtoBuilder formattedTime(String formattedTime) { this.formattedTime = formattedTime; return this; }

        public DoctorSlotDto build() {
            return new DoctorSlotDto(slotId, startTime, endTime, isBooked, formattedTime);
        }
    }
}
