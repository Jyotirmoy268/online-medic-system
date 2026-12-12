package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, Long> {

    @Query(value = """
            SELECT * FROM prescriptions
            WHERE appointment_id = ?1
            """, nativeQuery = true)
    Prescription getPrescription(Long appointmentId);
}