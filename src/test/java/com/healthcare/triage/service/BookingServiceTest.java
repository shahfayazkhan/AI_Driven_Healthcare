package com.healthcare.triage.service;

import com.healthcare.triage.domain.entity.*;
import com.healthcare.triage.domain.enums.AppointmentStatus;
import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.dto.AppointmentBookingDto;
import com.healthcare.triage.dto.AppointmentResponseDto;
import com.healthcare.triage.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DoctorSlotRepository doctorSlotRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private TriageAssessmentRepository triageAssessmentRepository;

    @Mock
    private TelegramNotificationService telegramNotificationService;

    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        bookingService = new BookingService(
                doctorRepository,
                doctorSlotRepository,
                appointmentRepository,
                patientRepository,
                triageAssessmentRepository,
                telegramNotificationService
        );
    }

    @Test
    @DisplayName("Should successfully book available doctor slot and trigger Telegram notification")
    void testBookAppointment_Success() {
        Doctor doctor = Doctor.builder()
                .id(10L)
                .name("Dr. Marcus Vance")
                .specialty(SpecialtyType.CARDIOLOGY)
                .hospitalOrClinic("St. Jude Heart Institute")
                .roomNumber("305")
                .build();

        DoctorSlot slot = DoctorSlot.builder()
                .id(50L)
                .doctor(doctor)
                .startTime(LocalDateTime.now().plusHours(2))
                .endTime(LocalDateTime.now().plusHours(3))
                .isBooked(false)
                .build();

        Patient patient = Patient.builder()
                .id(1L)
                .fullName("Alex Morgan")
                .email("alex.morgan@healthcare.org")
                .telegramChatId("123456789")
                .build();

        when(doctorRepository.findById(10L)).thenReturn(Optional.of(doctor));
        when(doctorSlotRepository.findById(50L)).thenReturn(Optional.of(slot));
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(i -> {
            Appointment appt = i.getArgument(0);
            appt.setId(999L);
            return appt;
        });
        when(telegramNotificationService.sendAppointmentConfirmation(any(Appointment.class), any())).thenReturn(true);

        AppointmentBookingDto dto = AppointmentBookingDto.builder()
                .patientId(1L)
                .doctorId(10L)
                .slotId(50L)
                .notes("Testing booking flow")
                .sendTelegramReminder(true)
                .build();

        AppointmentResponseDto response = bookingService.bookAppointment(dto);

        assertNotNull(response);
        assertEquals(999L, response.getAppointmentId());
        assertEquals("Dr. Marcus Vance", response.getDoctorName());
        assertEquals(AppointmentStatus.CONFIRMED, response.getStatus());
        assertTrue(slot.getIsBooked());

        verify(doctorSlotRepository, times(1)).save(slot);
        verify(telegramNotificationService, times(1)).sendAppointmentConfirmation(any(Appointment.class), any());
    }

    @Test
    @DisplayName("Should throw exception when attempting to book an already booked slot")
    void testBookAppointment_AlreadyBookedSlot() {
        Doctor doctor = Doctor.builder().id(10L).name("Dr. Marcus Vance").specialty(SpecialtyType.CARDIOLOGY).build();
        DoctorSlot slot = DoctorSlot.builder().id(50L).doctor(doctor).isBooked(true).build();

        when(doctorRepository.findById(10L)).thenReturn(Optional.of(doctor));
        when(doctorSlotRepository.findById(50L)).thenReturn(Optional.of(slot));

        AppointmentBookingDto dto = AppointmentBookingDto.builder()
                .patientId(1L)
                .doctorId(10L)
                .slotId(50L)
                .build();

        assertThrows(IllegalStateException.class, () -> bookingService.bookAppointment(dto));
    }
}
