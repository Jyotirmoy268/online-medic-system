
package com.onlinemedic.system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinemedic.system.entity.Doctor;
import com.onlinemedic.system.repository.DoctorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(
            DoctorRepository doctorRepository,
            PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register doctor
    public Doctor saveDoctor(Doctor doctor) {

        String hashedPassword =
                passwordEncoder.encode(doctor.getPassword());

        doctor.setPassword(hashedPassword);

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

        Doctor existingDoctor = doctorRepository
                .findById(doctor.getDoctorId())
                .orElseThrow();

        existingDoctor.setName(doctor.getName());
        existingDoctor.setEmail(doctor.getEmail());
        existingDoctor.setPhone(doctor.getPhone());
        existingDoctor.setSpecialization(doctor.getSpecialization());
        existingDoctor.setQualification(doctor.getQualification());
        existingDoctor.setExperience(doctor.getExperience());
        existingDoctor.setCity(doctor.getCity());
        existingDoctor.setDistrict(doctor.getDistrict());
        existingDoctor.setState(doctor.getState());

        return doctorRepository.save(existingDoctor);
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

    // login module
    public Doctor loginDoctor(String email, String password) {

        Doctor doctor = doctorRepository.findByEmail(email);

        if (doctor == null || doctor.getPassword() == null) {

            return null;
        }

        if (passwordEncoder.matches(password, doctor.getPassword())) {

            return doctor;
        }

        return null;
    }

    public void updatePhoto(Long id, String photo) {

        Doctor doctor = getDoctorById(id);

        if (doctor != null) {

            doctor.setPhoto(photo);

            doctorRepository.save(doctor);
        }
    }
}
