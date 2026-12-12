package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.Doctor;
import com.onlinemedic.system.entity.DoctorAvailability;
import com.onlinemedic.system.repository.DoctorRepository;
import com.onlinemedic.system.repository.DoctorAvailabilityRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorAvailabilityService {

    private final DoctorAvailabilityRepository availabilityRepository;
    private final DoctorRepository doctorRepository;

    public DoctorAvailabilityService(
            DoctorAvailabilityRepository availabilityRepository,
            DoctorRepository doctorRepository) {

        this.availabilityRepository = availabilityRepository;
        this.doctorRepository = doctorRepository;
    }


    // Add a new slot
    @Transactional
    public String addSlot(Long doctorId, LocalDate date,
                          LocalTime startTime, LocalTime endTime) {

        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);

        if (doctor == null) {
            return "Doctor not found!";
        }

        if (date == null || startTime == null || endTime == null) {
            return "All fields are required!";
        }

        if (!LocalDateTime.of(date, startTime)
                .isAfter(LocalDateTime.now())) {
            return "Select a future date and time!";
        }

        if (!startTime.isBefore(endTime)) {
            return "Invalid time range!";
        }

        if (availabilityRepository.checkOverlap(
                doctorId, date, startTime, endTime) > 0) {

            return "Time slot already exists or overlaps!";
        }

        DoctorAvailability slot = new DoctorAvailability();

        slot.setDoctor(doctor);
        slot.setAvailableDate(date);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);
        slot.setBooked(false);

        availabilityRepository.save(slot);

        return "success";
    }


    // Get all slots of a doctor
    public List<DoctorAvailability> getSlots(Long doctorId) {

        return availabilityRepository.getSlots(doctorId);
    }


    // Get available slots for patients
    public List<DoctorAvailability> getAvailableSlots(Long doctorId) {

        return availabilityRepository.getAvailableSlots(doctorId);
    }


    // Delete a slot
    @Transactional
    public String deleteSlot(Long slotId, Long doctorId) {

        DoctorAvailability slot = availabilityRepository
                .findById(slotId).orElse(null);

        if (slot == null) {
            return "Slot not found!";
        }

        if (!slot.getDoctor().getDoctorId().equals(doctorId)) {
            return "Access denied!";
        }

        if (slot.isBooked()) {
            return "Booked slots cannot be deleted!";
        }

        availabilityRepository.delete(slot);

        return "success";
    }
}