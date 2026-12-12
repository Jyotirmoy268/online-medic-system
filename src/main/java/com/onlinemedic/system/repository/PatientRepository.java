
package com.onlinemedic.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.onlinemedic.system.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndPatientIdNot(String email, Long patientId);
    Patient findByEmail(String email);
}
