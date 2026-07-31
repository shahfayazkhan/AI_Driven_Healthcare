package com.healthcare.triage.controller;

import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.dto.*;
import com.healthcare.triage.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Specialists & Appointments", description = "Doctor Directory, Slot Management & Appointment Booking Endpoints")
public class BookingController {

    private static final Logger log = LoggerFactory.getLogger(BookingController.class);

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/doctors")
    @Operation(summary = "Get Doctors Directory", description = "Retrieves all registered medical specialists, optionally filtered by SpecialtyType.")
    public ResponseEntity<List<DoctorDto>> getAllDoctors(
            @Parameter(description = "Filter by specialist type (e.g. CARDIOLOGY, NEUROLOGY)")
            @RequestParam(required = false) SpecialtyType specialty) {
        if (specialty != null) {
            return ResponseEntity.ok(bookingService.getDoctorsBySpecialty(specialty));
        }
        return ResponseEntity.ok(bookingService.getAllDoctors());
    }

    @GetMapping("/doctors/{doctorId}/slots")
    @Operation(summary = "Get Open Time Slots for Doctor", description = "Fetches all future available (non-booked) appointment time slots for a specific doctor ID.")
    public ResponseEntity<List<DoctorSlotDto>> getAvailableSlots(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        return ResponseEntity.ok(bookingService.getAvailableSlotsForDoctor(doctorId));
    }

    @PostMapping("/appointments")
    @Operation(summary = "Book Doctor Appointment", description = "Schedules an appointment for a specific slot ID, marks the slot booked, and dispatches a Telegram reminder if enabled.")
    public ResponseEntity<AppointmentResponseDto> bookAppointment(@Valid @RequestBody AppointmentBookingDto dto) {
        log.info("Booking request received for doctor ID: {}", dto.getDoctorId());
        AppointmentResponseDto response = bookingService.bookAppointment(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/appointments/patient/{patientId}")
    @Operation(summary = "Get Patient Appointment History", description = "Returns all confirmed/scheduled appointments for a given patient ID.")
    public ResponseEntity<List<AppointmentResponseDto>> getPatientAppointments(
            @Parameter(description = "Patient ID") @PathVariable Long patientId) {
        return ResponseEntity.ok(bookingService.getPatientAppointments(patientId));
    }
}
