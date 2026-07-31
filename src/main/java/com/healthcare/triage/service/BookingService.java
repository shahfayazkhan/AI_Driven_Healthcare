package com.healthcare.triage.service;

import com.healthcare.triage.domain.entity.*;
import com.healthcare.triage.domain.enums.AppointmentStatus;
import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.dto.*;
import com.healthcare.triage.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    private final DoctorRepository doctorRepository;
    private final DoctorSlotRepository doctorSlotRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final TriageAssessmentRepository triageAssessmentRepository;
    private final TelegramNotificationService telegramNotificationService;

    public BookingService(DoctorRepository doctorRepository, DoctorSlotRepository doctorSlotRepository, AppointmentRepository appointmentRepository, PatientRepository patientRepository, TriageAssessmentRepository triageAssessmentRepository, TelegramNotificationService telegramNotificationService) {
        this.doctorRepository = doctorRepository;
        this.doctorSlotRepository = doctorSlotRepository;
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.triageAssessmentRepository = triageAssessmentRepository;
        this.telegramNotificationService = telegramNotificationService;
    }

    @Transactional(readOnly = true)
    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::mapToDoctorDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DoctorDto> getDoctorsBySpecialty(SpecialtyType specialty) {
        return doctorRepository.findBySpecialty(specialty).stream()
                .map(this::mapToDoctorDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DoctorSlotDto> getAvailableSlotsForDoctor(Long doctorId) {
        return doctorSlotRepository.findByDoctorIdAndIsBookedFalseAndStartTimeAfterOrderByStartTimeAsc(doctorId, LocalDateTime.now())
                .stream()
                .map(this::mapToSlotDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public AppointmentResponseDto bookAppointment(AppointmentBookingDto dto) {
        log.info("Booking appointment for doctorId: {}, slotId: {}, patientId: {}", dto.getDoctorId(), dto.getSlotId(), dto.getPatientId());

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with ID: " + dto.getDoctorId()));

        DoctorSlot slot = doctorSlotRepository.findById(dto.getSlotId())
                .orElseThrow(() -> new IllegalArgumentException("Slot not found with ID: " + dto.getSlotId()));

        if (Boolean.TRUE.equals(slot.getIsBooked())) {
            throw new IllegalStateException("Doctor time slot is already booked! Please select another available slot.");
        }

        Patient patient = resolveOrCreatePatient(dto);

        TriageAssessment triageAssessment = null;
        if (dto.getTriageAssessmentId() != null) {
            triageAssessment = triageAssessmentRepository.findById(dto.getTriageAssessmentId()).orElse(null);
        }

        slot.setIsBooked(true);
        doctorSlotRepository.save(slot);

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .slot(slot)
                .triageAssessment(triageAssessment)
                .status(AppointmentStatus.CONFIRMED)
                .notes(dto.getNotes() != null ? dto.getNotes() : "Appointment booked via Healthcare Portal")
                .telegramReminderSent(false)
                .build();

        appointment = appointmentRepository.save(appointment);

        boolean reminderSent = false;
        if (!Boolean.FALSE.equals(dto.getSendTelegramReminder())) {
            reminderSent = telegramNotificationService.sendAppointmentConfirmation(appointment, dto.getTelegramChatId());
            if (reminderSent) {
                appointment.setTelegramReminderSent(true);
                appointmentRepository.save(appointment);
            }
        }

        return mapToAppointmentResponseDto(appointment);
    }

    @Transactional
    public AppointmentResponseDto autoBookNextAvailableSlot(Long patientId, SpecialtyType specialty, Long triageAssessmentId, String notes) {
        log.info("Auto-booking next available slot for specialty: {} and patientId: {}", specialty, patientId);

        List<DoctorSlot> slots = doctorSlotRepository.findAvailableSlotsBySpecialty(specialty, LocalDateTime.now());
        if (slots.isEmpty()) {
            log.warn("No available slots found for specialty {}, trying General Practitioner fallback", specialty);
            slots = doctorSlotRepository.findAvailableSlotsBySpecialty(SpecialtyType.GENERAL_PRACTITIONER, LocalDateTime.now());
        }

        if (slots.isEmpty()) {
            log.error("No available doctor slots found in system for auto booking.");
            return null;
        }

        DoctorSlot selectedSlot = slots.get(0);
        Doctor doctor = selectedSlot.getDoctor();
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with ID: " + patientId));

        AppointmentBookingDto bookingDto = AppointmentBookingDto.builder()
                .patientId(patient.getId())
                .patientName(patient.getFullName())
                .patientEmail(patient.getEmail())
                .telegramChatId(patient.getTelegramChatId())
                .doctorId(doctor.getId())
                .slotId(selectedSlot.getId())
                .triageAssessmentId(triageAssessmentId)
                .notes(notes)
                .sendTelegramReminder(true)
                .build();

        return bookAppointment(bookingDto);
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponseDto> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientIdOrderByCreatedAtDesc(patientId).stream()
                .map(this::mapToAppointmentResponseDto)
                .collect(Collectors.toList());
    }

    private Patient resolveOrCreatePatient(AppointmentBookingDto dto) {
        if (dto.getPatientId() != null) {
            Patient p = patientRepository.findById(dto.getPatientId()).orElse(null);
            if (p != null) {
                if (dto.getTelegramChatId() != null && !dto.getTelegramChatId().isBlank()) {
                    p.setTelegramChatId(dto.getTelegramChatId());
                    patientRepository.save(p);
                }
                return p;
            }
        }
        
        String email = dto.getPatientEmail() != null ? dto.getPatientEmail() : "patient." + System.currentTimeMillis() + "@healthcare.org";
        return patientRepository.findByEmail(email).orElseGet(() -> patientRepository.save(Patient.builder()
                .fullName(dto.getPatientName() != null ? dto.getPatientName() : "John Doe")
                .email(email)
                .phoneNumber(dto.getPatientPhone() != null ? dto.getPatientPhone() : "+1-555-0199")
                .telegramChatId(dto.getTelegramChatId())
                .age(35)
                .gender("Unspecified")
                .build()));
    }

    private DoctorDto mapToDoctorDto(Doctor d) {
        List<DoctorSlotDto> slotDtos = d.getAvailableSlots().stream()
                .filter(s -> !Boolean.TRUE.equals(s.getIsBooked()) && s.getStartTime().isAfter(LocalDateTime.now()))
                .map(this::mapToSlotDto)
                .collect(Collectors.toList());

        return DoctorDto.builder()
                .doctorId(d.getId())
                .name(d.getName())
                .specialty(d.getSpecialty())
                .specialtyDisplayName(d.getSpecialty().getDisplayName())
                .hospitalOrClinic(d.getHospitalOrClinic())
                .roomNumber(d.getRoomNumber())
                .rating(d.getRating())
                .yearsOfExperience(d.getYearsOfExperience())
                .bio(d.getBio())
                .avatarUrl(d.getAvatarUrl())
                .availableSlots(slotDtos)
                .build();
    }

    private DoctorSlotDto mapToSlotDto(DoctorSlot slot) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEE, MMM d @ hh:mm a");
        return DoctorSlotDto.builder()
                .slotId(slot.getId())
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .isBooked(slot.getIsBooked())
                .formattedTime(slot.getStartTime().format(fmt))
                .build();
    }

    private AppointmentResponseDto mapToAppointmentResponseDto(Appointment appt) {
        return AppointmentResponseDto.builder()
                .appointmentId(appt.getId())
                .patientId(appt.getPatient().getId())
                .patientName(appt.getPatient().getFullName())
                .doctorId(appt.getDoctor().getId())
                .doctorName(appt.getDoctor().getName())
                .doctorSpecialty(appt.getDoctor().getSpecialty())
                .doctorSpecialtyName(appt.getDoctor().getSpecialty().getDisplayName())
                .hospitalOrClinic(appt.getDoctor().getHospitalOrClinic())
                .roomNumber(appt.getDoctor().getRoomNumber())
                .appointmentStartTime(appt.getSlot().getStartTime())
                .appointmentEndTime(appt.getSlot().getEndTime())
                .status(appt.getStatus())
                .notes(appt.getNotes())
                .telegramReminderSent(appt.getTelegramReminderSent())
                .bookingTime(appt.getCreatedAt())
                .build();
    }
}
