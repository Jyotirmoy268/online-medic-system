
package com.onlinemedic.system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinemedic.system.entity.Patient;
import com.onlinemedic.system.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Register a new patient
    public Patient savePatient(Patient patient) {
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
        return patientRepository.save(patient);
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
}
