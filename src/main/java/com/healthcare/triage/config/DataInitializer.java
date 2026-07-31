package com.healthcare.triage.config;

import com.healthcare.triage.domain.entity.Doctor;
import com.healthcare.triage.domain.entity.DoctorSlot;
import com.healthcare.triage.domain.entity.Patient;
import com.healthcare.triage.domain.enums.SpecialtyType;
import com.healthcare.triage.repository.DoctorRepository;
import com.healthcare.triage.repository.DoctorSlotRepository;
import com.healthcare.triage.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final DoctorRepository doctorRepository;
    private final DoctorSlotRepository doctorSlotRepository;
    private final PatientRepository patientRepository;

    public DataInitializer(DoctorRepository doctorRepository, DoctorSlotRepository doctorSlotRepository, PatientRepository patientRepository) {
        this.doctorRepository = doctorRepository;
        this.doctorSlotRepository = doctorSlotRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (doctorRepository.count() > 0) {
            log.info("Database already seeded with doctors and slots. Skipping data initialization.");
            return;
        }

        log.info("Seeding initial medical specialists, patient profiles, and availability slots...");

        Patient defaultPatient = Patient.builder()
                .fullName("Alex Morgan")
                .email("alex.morgan@healthcare.org")
                .phoneNumber("+1-555-0147")
                .telegramChatId("123456789")
                .age(34)
                .gender("Female")
                .medicalHistorySummary("No known drug allergies. Mild seasonal rhinitis.")
                .build();
        patientRepository.save(defaultPatient);

        List<Doctor> doctors = List.of(
            Doctor.builder()
                .name("Dr. Sarah Jenkins, MD")
                .specialty(SpecialtyType.GENERAL_PRACTITIONER)
                .hospitalOrClinic("Central Community Health Clinic")
                .roomNumber("102")
                .rating(4.9)
                .yearsOfExperience(12)
                .bio("Board-certified primary care physician specializing in comprehensive healthcare and preventative triage.")
                .avatarUrl("https://images.unsplash.com/photo-1559839734-2b71ea197ec2?auto=format&fit=crop&w=300&q=80")
                .build(),

            Doctor.builder()
                .name("Dr. Marcus Vance, FACC")
                .specialty(SpecialtyType.CARDIOLOGY)
                .hospitalOrClinic("St. Jude Heart Institute")
                .roomNumber("305")
                .rating(4.95)
                .yearsOfExperience(18)
                .bio("Leading consultant cardiologist specializing in acute coronary syndrome, chest pain management, and arrhythmia.")
                .avatarUrl("https://images.unsplash.com/photo-1622253692010-333f2da6031d?auto=format&fit=crop&w=300&q=80")
                .build(),

            Doctor.builder()
                .name("Dr. Elena Rostova, MD, PhD")
                .specialty(SpecialtyType.NEUROLOGY)
                .hospitalOrClinic("Metropolitan Neuroscience Center")
                .roomNumber("412")
                .rating(4.88)
                .yearsOfExperience(15)
                .bio("Specialist in cerebrovascular health, severe migraine management, and nerve disorder diagnostics.")
                .avatarUrl("https://images.unsplash.com/photo-1594824813566-78a0d9e11500?auto=format&fit=crop&w=300&q=80")
                .build(),

            Doctor.builder()
                .name("Dr. David K. Sterling, MD")
                .specialty(SpecialtyType.PULMONOLOGY)
                .hospitalOrClinic("Pulmonary & Respiratory Care Pavilion")
                .roomNumber("210")
                .rating(4.85)
                .yearsOfExperience(14)
                .bio("Expert in acute respiratory infections, asthma management, and pulmonary diagnostics.")
                .avatarUrl("https://images.unsplash.com/photo-1537368910025-700350fe46c7?auto=format&fit=crop&w=300&q=80")
                .build(),

            Doctor.builder()
                .name("Dr. Chloe Bennett, MD")
                .specialty(SpecialtyType.DERMATOLOGY)
                .hospitalOrClinic("Aesthetic Skin & Dermatology Clinic")
                .roomNumber("118")
                .rating(4.92)
                .yearsOfExperience(10)
                .bio("Consultant dermatologist specializing in allergic dermatitis, inflammatory skin conditions, and clinical lesions.")
                .avatarUrl("https://images.unsplash.com/photo-1614608682850-e0d6ed316d47?auto=format&fit=crop&w=300&q=80")
                .build(),

            Doctor.builder()
                .name("Dr. Robert Thornton, MS (Orth)")
                .specialty(SpecialtyType.ORTHOPEDICS)
                .hospitalOrClinic("Orthopedic Bone & Joint Surgery Center")
                .roomNumber("501")
                .rating(4.90)
                .yearsOfExperience(16)
                .bio("Senior orthopedic surgeon focused on joint sprains, sports injuries, and acute spine care.")
                .avatarUrl("https://images.unsplash.com/photo-1582750433449-648ed127bb54?auto=format&fit=crop&w=300&q=80")
                .build()
        );

        doctors = doctorRepository.saveAll(doctors);

        LocalDateTime baseTime = LocalDateTime.now().plusHours(2).withMinute(0).withSecond(0).withNano(0);
        List<DoctorSlot> slotsToSave = new ArrayList<>();

        for (Doctor doctor : doctors) {
            for (int day = 0; day < 5; day++) {
                int[] hours = {9, 11, 14, 16};
                for (int hour : hours) {
                    LocalDateTime slotStart = baseTime.plusDays(day).withHour(hour);
                    LocalDateTime slotEnd = slotStart.plusMinutes(45);

                    DoctorSlot slot = DoctorSlot.builder()
                            .doctor(doctor)
                            .startTime(slotStart)
                            .endTime(slotEnd)
                            .isBooked(false)
                            .build();

                    slotsToSave.add(slot);
                }
            }
        }

        doctorSlotRepository.saveAll(slotsToSave);
        log.info("Successfully initialized {} doctors with {} available time slots.", doctors.size(), slotsToSave.size());
    }
}
