/**
 * AetherCare AI Healthcare Triage & Booking - Application Logic
 */

document.addEventListener('DOMContentLoaded', () => {
    // Core State Variables
    let selectedDoctorForBooking = null;
    let selectedSlotId = null;
    let currentTriageAssessmentId = null;

    // DOM Elements
    const painScoreInput = document.getElementById('painScore');
    const painValBadge = document.getElementById('painVal');
    const symptomChips = document.querySelectorAll('.chip');
    const symptomsText = document.getElementById('symptomsText');
    const triageForm = document.getElementById('triageForm');
    const btnSubmitTriage = document.getElementById('btnSubmitTriage');

    const triagePlaceholder = document.getElementById('triagePlaceholder');
    const triageResultContainer = document.getElementById('triageResultContainer');
    const emergencyAlert = document.getElementById('emergencyAlert');
    const emergencyMessage = document.getElementById('emergencyMessage');
    const severityLabel = document.getElementById('severityLabel');
    const severityBarFill = document.getElementById('severityBarFill');
    const severityDescription = document.getElementById('severityDescription');
    const recSpecialtyName = document.getElementById('recSpecialtyName');
    const recSpecialtyScope = document.getElementById('recSpecialtyScope');
    const conditionsList = document.getElementById('conditionsList');
    const adviceText = document.getElementById('adviceText');
    const autoBookSuccessBox = document.getElementById('autoBookSuccessBox');

    const abDoctorName = document.getElementById('abDoctorName');
    const abSlotTime = document.getElementById('abSlotTime');
    const abLocation = document.getElementById('abLocation');

    const navLinks = document.querySelectorAll('.nav-link');
    const sections = document.querySelectorAll('.content-section');
    const specialtyFilter = document.getElementById('specialtyFilter');
    const doctorsGrid = document.getElementById('doctorsGrid');
    const appointmentsList = document.getElementById('appointmentsList');
    const btnRefreshAppointments = document.getElementById('btnRefreshAppointments');

    // Modals
    const bookingModal = document.getElementById('bookingModal');
    const btnCloseBookingModal = document.getElementById('btnCloseBookingModal');
    const btnCancelBooking = document.getElementById('btnCancelBooking');
    const btnConfirmBooking = document.getElementById('btnConfirmBooking');
    const slotsContainer = document.getElementById('slotsContainer');

    const telegramModal = document.getElementById('telegramModal');
    const btnOpenTelegramModal = document.getElementById('btnOpenTelegramModal');
    const btnCloseTelegramModal = document.getElementById('btnCloseTelegramModal');
    const btnCloseTg = document.getElementById('btnCloseTg');
    const btnSendTestTelegram = document.getElementById('btnSendTestTelegram');
    const tgStatusMsg = document.getElementById('tgStatusMsg');

    // --- 1. Event Listeners & UI Controls ---
    if (painScoreInput) {
        painScoreInput.addEventListener('input', (e) => {
            painValBadge.textContent = e.target.value;
        });
    }

    symptomChips.forEach(chip => {
        chip.addEventListener('click', () => {
            const text = chip.getAttribute('data-symptom');
            symptomsText.value = text;
            symptomsText.focus();
        });
    });

    // Navigation Tabs
    navLinks.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();
            const targetId = link.getAttribute('href').replace('#', '');
            
            navLinks.forEach(l => l.classList.remove('active'));
            sections.forEach(s => s.classList.remove('active'));

            link.classList.add('active');
            const targetSection = document.getElementById(targetId);
            if (targetSection) {
                targetSection.classList.add('active');
            }

            if (targetId === 'specialists-section') {
                loadDoctors();
            } else if (targetId === 'appointments-section') {
                loadAppointments();
            }
        });
    });

    // --- 2. Triage Form Submission ---
    triageForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const payload = {
            patientName: document.getElementById('patientName').value.trim(),
            age: parseInt(document.getElementById('patientAge').value, 10),
            gender: document.getElementById('patientGender').value,
            symptoms: symptomsText.value.trim(),
            duration: document.getElementById('symptomDuration').value.trim(),
            painScore: parseInt(painScoreInput.value, 10),
            autoBookAppointment: document.getElementById('autoBookCheck').checked
        };

        // Loading state
        setBtnLoading(btnSubmitTriage, true);

        try {
            const response = await fetch('/api/triage/assess', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                throw new Error('Server error assessing symptoms');
            }

            const data = await response.json();
            renderTriageResult(data);
        } catch (err) {
            alert('Failed to process AI triage: ' + err.message);
        } finally {
            setBtnLoading(btnSubmitTriage, false);
        }
    });

    function renderTriageResult(data) {
        currentTriageAssessmentId = data.assessmentId;

        triagePlaceholder.classList.add('hidden');
        triageResultContainer.classList.remove('hidden');

        // Emergency Alert
        if (data.isEmergency) {
            emergencyAlert.classList.remove('hidden');
            emergencyMessage.textContent = data.emergencyActionMessage || "Immediate emergency evaluation required!";
        } else {
            emergencyAlert.classList.add('hidden');
        }

        // Severity Box
        const level = data.severityLevel;
        severityLabel.textContent = level;
        severityLabel.className = 'severity-badge badge-' + level.toLowerCase();
        severityDescription.textContent = data.severityDescription || "Clinical triage score.";

        // Severity Bar Fill
        severityBarFill.className = 'severity-bar-fill fill-' + level.toLowerCase();
        let pct = 25;
        if (level === 'EMERGENCY') pct = 95;
        else if (level === 'URGENT') pct = 75;
        else if (level === 'ROUTINE') pct = 45;
        severityBarFill.style.width = pct + '%';

        // Specialist Recommendation
        recSpecialtyName.textContent = data.recommendedSpecialtyName || data.recommendedSpecialty;
        recSpecialtyScope.textContent = `Recommended for ${level.toLowerCase()} medical consultation based on reported clinical presentation.`;

        // Potential Conditions
        conditionsList.innerHTML = '';
        if (data.potentialConditions && data.potentialConditions.length > 0) {
            data.potentialConditions.forEach(cond => {
                const li = document.createElement('li');
                li.textContent = cond;
                conditionsList.appendChild(li);
            });
        }

        // Home Care Advice
        adviceText.textContent = data.homeCareAdvice || "Consult your primary physician for comprehensive checkup.";

        // Auto Book Success Box
        if (data.autoBookedAppointment) {
            autoBookSuccessBox.classList.remove('hidden');
            abDoctorName.textContent = data.autoBookedAppointment.doctorName;
            abSlotTime.textContent = new Date(data.autoBookedAppointment.appointmentStartTime).toLocaleString();
            abLocation.textContent = `${data.autoBookedAppointment.hospitalOrClinic}, Room ${data.autoBookedAppointment.roomNumber}`;
        } else {
            autoBookSuccessBox.classList.add('hidden');
        }
    }

    // --- 3. Doctors & Specialist Booking ---
    if (specialtyFilter) {
        specialtyFilter.addEventListener('change', () => {
            loadDoctors(specialtyFilter.value);
        });
    }

    async function loadDoctors(specialty = '') {
        doctorsGrid.innerHTML = '<div class="text-sub">Loading specialists...</div>';

        let url = '/api/doctors';
        if (specialty) url += '?specialty=' + specialty;

        try {
            const res = await fetch(url);
            const doctors = await res.json();

            if (!doctors || doctors.length === 0) {
                doctorsGrid.innerHTML = '<div class="text-sub">No specialists found for selected filter.</div>';
                return;
            }

            doctorsGrid.innerHTML = '';
            doctors.forEach(doc => {
                const card = document.createElement('div');
                card.className = 'doctor-card';
                card.innerHTML = `
                    <div>
                        <div class="doc-profile">
                            <img src="${doc.avatarUrl || 'https://images.unsplash.com/photo-1559839734-2b71ea197ec2?auto=format&fit=crop&w=300&q=80'}" class="doc-avatar" alt="${doc.name}">
                            <div class="doc-info">
                                <h3>${doc.name}</h3>
                                <span class="badge-specialty">${doc.specialtyDisplayName}</span>
                                <div class="text-sub mt-1" style="font-size: 0.8rem;">
                                    <i class="fa-solid fa-hospital"></i> ${doc.hospitalOrClinic} (Room ${doc.roomNumber})
                                </div>
                            </div>
                        </div>
                        <p class="doc-bio">${doc.bio || 'Consultant physician.'}</p>
                    </div>
                    <div>
                        <div class="doc-meta">
                            <span>⭐ ${doc.rating} / 5.0 Rating</span>
                            <span>💼 ${doc.yearsOfExperience} Yrs Experience</span>
                        </div>
                        <button class="btn btn-primary btn-block btn-book-doc" data-id="${doc.doctorId}">
                            <i class="fa-solid fa-calendar-plus"></i> View Available Slots (${doc.availableSlots ? doc.availableSlots.length : 0})
                        </button>
                    </div>
                `;
                doctorsGrid.appendChild(card);
            });

            // Add click events to book buttons
            document.querySelectorAll('.btn-book-doc').forEach(btn => {
                btn.addEventListener('click', () => {
                    const docId = parseInt(btn.getAttribute('data-id'), 10);
                    const doctor = doctors.find(d => d.doctorId === docId);
                    openBookingModal(doctor);
                });
            });

        } catch (err) {
            doctorsGrid.innerHTML = '<div class="text-sub">Failed to load specialists directory.</div>';
        }
    }

    function openBookingModal(doctor) {
        selectedDoctorForBooking = doctor;
        selectedSlotId = null;

        document.getElementById('modalDoctorName').textContent = doctor.name;
        document.getElementById('modalDoctorSpecialty').textContent = doctor.specialtyDisplayName;
        document.getElementById('modalDoctorClinic').textContent = `${doctor.hospitalOrClinic} (Room ${doctor.roomNumber})`;
        document.getElementById('modalDoctorAvatar').src = doctor.avatarUrl;

        slotsContainer.innerHTML = '';
        if (doctor.availableSlots && doctor.availableSlots.length > 0) {
            doctor.availableSlots.forEach(slot => {
                const btn = document.createElement('button');
                btn.className = 'slot-btn';
                btn.textContent = slot.formattedTime;
                btn.addEventListener('click', () => {
                    document.querySelectorAll('.slot-btn').forEach(b => b.classList.remove('selected'));
                    btn.classList.add('selected');
                    selectedSlotId = slot.slotId;
                });
                slotsContainer.appendChild(btn);
            });
        } else {
            slotsContainer.innerHTML = '<div class="text-sub">No available slots for this specialist.</div>';
        }

        bookingModal.classList.remove('hidden');
    }

    if (btnCloseBookingModal) btnCloseBookingModal.addEventListener('click', () => bookingModal.classList.add('hidden'));
    if (btnCancelBooking) btnCancelBooking.addEventListener('click', () => bookingModal.classList.add('hidden'));

    if (btnConfirmBooking) {
        btnConfirmBooking.addEventListener('click', async () => {
            if (!selectedDoctorForBooking || !selectedSlotId) {
                alert('Please select a time slot first!');
                return;
            }

            const payload = {
                patientId: 1, // Default patient Alex Morgan
                patientName: document.getElementById('patientName').value || 'Alex Morgan',
                telegramChatId: document.getElementById('modalTelegramChatId').value || '123456789',
                doctorId: selectedDoctorForBooking.doctorId,
                slotId: selectedSlotId,
                triageAssessmentId: currentTriageAssessmentId,
                notes: document.getElementById('modalNotes').value,
                sendTelegramReminder: true
            };

            try {
                const res = await fetch('/api/appointments', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(payload)
                });

                if (!res.ok) {
                    const err = await res.json();
                    throw new Error(err.message || 'Booking failed');
                }

                alert('🎉 Appointment successfully booked! Telegram confirmation dispatched.');
                bookingModal.classList.add('hidden');
                loadDoctors();
            } catch (err) {
                alert('Booking Error: ' + err.message);
            }
        });
    }

    // --- 4. Appointments List ---
    if (btnRefreshAppointments) {
        btnRefreshAppointments.addEventListener('click', () => loadAppointments());
    }

    async function loadAppointments() {
        appointmentsList.innerHTML = '<div class="text-sub">Loading booked appointments...</div>';

        try {
            const res = await fetch('/api/appointments/patient/1');
            const appts = await res.json();

            if (!appts || appts.length === 0) {
                appointmentsList.innerHTML = '<div class="text-sub">No appointments currently booked.</div>';
                return;
            }

            appointmentsList.innerHTML = '';
            appts.forEach(a => {
                const item = document.createElement('div');
                item.className = 'appointment-item';
                item.innerHTML = `
                    <div>
                        <div style="font-weight: 800; font-size: 1.1rem; color: #FFF;">
                            👨‍⚕️ ${a.doctorName}
                        </div>
                        <div class="text-cyan" style="font-size: 0.85rem; font-weight: 700;">
                            🩺 ${a.doctorSpecialtyName} • ${a.hospitalOrClinic} (Room ${a.roomNumber})
                        </div>
                        <div class="text-sub mt-1" style="font-size: 0.8rem;">
                            📅 Time: ${new Date(a.appointmentStartTime).toLocaleString()}
                        </div>
                    </div>
                    <div>
                        <span class="severity-badge badge-routine">${a.status}</span>
                        <div style="font-size: 0.75rem; color: var(--primary); margin-top: 0.5rem;">
                            <i class="fa-brands fa-telegram"></i> Telegram Reminder: ${a.telegramReminderSent ? 'DISPATCHED' : 'PENDING'}
                        </div>
                    </div>
                `;
                appointmentsList.appendChild(item);
            });
        } catch (err) {
            appointmentsList.innerHTML = '<div class="text-sub">Failed to load appointments.</div>';
        }
    }

    // --- 5. Telegram Modal & Test ---
    if (btnOpenTelegramModal) btnOpenTelegramModal.addEventListener('click', () => telegramModal.classList.remove('hidden'));
    if (btnCloseTelegramModal) btnCloseTelegramModal.addEventListener('click', () => telegramModal.classList.add('hidden'));
    if (btnCloseTg) btnCloseTg.addEventListener('click', () => telegramModal.classList.add('hidden'));

    if (btnSendTestTelegram) {
        btnSendTestTelegram.addEventListener('click', async () => {
            const chatId = document.getElementById('tgTestChatId').value.trim();
            const msg = document.getElementById('tgCustomMsg').value.trim();

            tgStatusMsg.classList.remove('hidden');
            tgStatusMsg.className = 'status-alert text-sub';
            tgStatusMsg.textContent = 'Dispatching Telegram test message...';

            try {
                const res = await fetch('/api/telegram/test', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ chatId: chatId, customMessage: msg })
                });

                const data = await res.json();
                if (data.success) {
                    tgStatusMsg.className = 'status-alert text-emerald';
                    tgStatusMsg.textContent = '✅ Message dispatched successfully to Telegram API!';
                } else {
                    tgStatusMsg.className = 'status-alert text-sub';
                    tgStatusMsg.textContent = 'ℹ️ ' + data.message;
                }
            } catch (err) {
                tgStatusMsg.className = 'status-alert text-sub';
                tgStatusMsg.textContent = 'Error sending Telegram message: ' + err.message;
            }
        });
    }

    function setBtnLoading(btn, isLoading) {
        const text = btn.querySelector('.btn-text');
        const loader = btn.querySelector('.btn-loader');
        if (isLoading) {
            if (text) text.classList.add('hidden');
            if (loader) loader.classList.remove('hidden');
            btn.disabled = true;
        } else {
            if (text) text.classList.remove('hidden');
            if (loader) loader.classList.add('hidden');
            btn.disabled = false;
        }
    }
});
