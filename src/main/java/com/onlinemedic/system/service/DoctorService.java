
package com.onlinemedic.system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinemedic.system.entity.Doctor;
import com.onlinemedic.system.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // Register doctor
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // Get doctor by ID
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    // Update doctor
    public Doctor updateDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Delete doctor
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    // checking mail is present or not
    public boolean isEmailRegistered(String email) {

        return doctorRepository.existsByEmail(email);
    }

    // checking another doctors are using this mail or not
    public boolean isEmailUsedByAnotherDoctor(String email, Long doctorId) {

        return doctorRepository.existsByEmailAndDoctorIdNot(email, doctorId);
    }

    // doctor searching
    public List<Doctor> searchDoctors(
            String name,
            String specialization,
            String city,
            String district,
            String state) {

        return doctorRepository.searchDoctors(
                name.trim(),
                specialization.trim(),
                city.trim(),
                district.trim(),
                state.trim()
        );
    }
}
