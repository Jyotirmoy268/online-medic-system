package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    @Query(value = """
            SELECT * FROM appointments
            WHERE patient_id = ?1
            ORDER BY appointment_id DESC
            """, nativeQuery = true)
    List<Appointment> getPatientAppointments(Long patientId);


    @Query(value = """
            SELECT a.* FROM appointments a
            JOIN doctor_availability d
            ON a.availability_id = d.availability_id
            WHERE d.doctor_id = ?1
            ORDER BY d.available_date, d.start_time
            """, nativeQuery = true)
    List<Appointment> getDoctorAppointments(Long doctorId);
}