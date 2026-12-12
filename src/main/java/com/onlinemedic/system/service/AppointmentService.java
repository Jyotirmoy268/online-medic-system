package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.*;
import com.onlinemedic.system.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorAvailabilityRepository availabilityRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorAvailabilityRepository availabilityRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.availabilityRepository = availabilityRepository;
    }

    @Transactional
    public String bookAppointment(Long patientId, Long slotId) {

        Patient patient = patientRepository
                .findById(patientId).orElse(null);

        DoctorAvailability slot =
                availabilityRepository.getSlotForBooking(slotId);

        if (patient == null || slot == null) {
            return "Invalid patient or slot!";
        }

        if (slot.isBooked()) {
            return "This slot is already booked!";
        }

        if (!LocalDateTime.of(slot.getAvailableDate(),
                slot.getStartTime()).isAfter(LocalDateTime.now())) {

            return "This slot has expired!";
        }

        Appointment appointment = new Appointment();

        appointment.setPatient(patient);
        appointment.setAvailability(slot);
        appointment.setStatus("BOOKED");

        appointmentRepository.save(appointment);

        slot.setBooked(true);
        availabilityRepository.save(slot);

        return "success";
    }

    // Get patient appointments
    public List<Appointment> getPatientAppointments(Long patientId) {

        return appointmentRepository.getPatientAppointments(patientId);
    }


    // Get doctor appointments
    public List<Appointment> getDoctorAppointments(Long doctorId) {

        return appointmentRepository.getDoctorAppointments(doctorId);
    }

    //get all appointments
    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }


    // Complete an appointment
    @Transactional
    public String completeAppointment(Long id, Long doctorId) {

        Appointment appointment = appointmentRepository
                .findById(id).orElse(null);

        if (appointment == null) {
            return "Appointment not found!";
        }

        if (!appointment.getAvailability().getDoctor()
                .getDoctorId().equals(doctorId)) {

            return "Access denied!";
        }

        appointment.setStatus("COMPLETED");

        appointmentRepository.save(appointment);

        return "success";
    }
}