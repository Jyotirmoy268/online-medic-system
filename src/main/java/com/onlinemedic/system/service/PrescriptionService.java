package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.*;
import com.onlinemedic.system.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;

    public PrescriptionService(
            PrescriptionRepository prescriptionRepository,
            AppointmentRepository appointmentRepository) {

        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment getAppointment(Long id) {

        return appointmentRepository.findById(id).orElse(null);
    }

    public Prescription getPrescription(Long appointmentId) {

        return prescriptionRepository.getPrescription(appointmentId);
    }

    @Transactional
    public String savePrescription(Long appointmentId,
                                   Long doctorId,
                                   String diagnosis,
                                   String medicines,
                                   String advice) {

        Appointment appointment = getAppointment(appointmentId);

        if (appointment == null) {
            return "Appointment not found!";
        }

        if (!appointment.getAvailability().getDoctor()
                .getDoctorId().equals(doctorId)) {
            return "Access denied!";
        }

        if (!"COMPLETED".equals(appointment.getStatus())) {
            return "Complete the appointment first!";
        }

        Prescription prescription = getPrescription(appointmentId);

        if (prescription == null) {
            prescription = new Prescription();
        }

        prescription.setAppointment(appointment);
        prescription.setDiagnosis(diagnosis);
        prescription.setMedicines(medicines);
        prescription.setAdvice(advice);

        prescriptionRepository.save(prescription);

        return "success";
    }
}