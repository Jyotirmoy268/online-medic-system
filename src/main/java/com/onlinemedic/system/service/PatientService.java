
package com.onlinemedic.system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinemedic.system.entity.Patient;
import com.onlinemedic.system.repository.PatientRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientService(
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder) {

        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new patient
    public Patient savePatient(Patient patient) {

        String hashedPassword =
                passwordEncoder.encode(patient.getPassword());

        patient.setPassword(hashedPassword);

        return patientRepository.save(patient);
    }

    // Get all registered patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    // Find patient by ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    // Update patient details
    public Patient updatePatient(Patient patient) {

        Patient existingPatient = patientRepository
                .findById(patient.getPatientId())
                .orElseThrow();

        existingPatient.setName(patient.getName());
        existingPatient.setEmail(patient.getEmail());
        existingPatient.setPhone(patient.getPhone());

        return patientRepository.save(existingPatient);
    }

    // Delete patient by ID
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    // checking if mail is already registered
    public boolean isEmailRegistered(String email) {
        return patientRepository.existsByEmail(email);
    }

    // is the mail is used by another patient
    public boolean isEmailUsedByAnotherPatient(String email, Long patientId) {
        return patientRepository.existsByEmailAndPatientIdNot(email, patientId);
    }

    // patient login module
    public Patient loginPatient(String email, String password) {

        Patient patient = patientRepository.findByEmail(email);

        if (patient == null || patient.getPassword() == null) {

            return null;
        }

        if (passwordEncoder.matches(password, patient.getPassword())) {

            return patient;
        }

        return null;
    }

    public void updatePhoto(Long id, String photo) {

        Patient patient = getPatientById(id);

        if (patient != null) {

            patient.setPhoto(photo);

            patientRepository.save(patient);
        }
    }
}
