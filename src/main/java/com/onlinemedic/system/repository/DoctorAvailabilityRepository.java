package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.DoctorAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface DoctorAvailabilityRepository
        extends JpaRepository<DoctorAvailability, Long> {

    @Query(value = """
            SELECT * FROM doctor_availability
            WHERE doctor_id = ?1
            ORDER BY available_date, start_time
            """, nativeQuery = true)
    List<DoctorAvailability> getSlots(Long doctorId);


    @Query(value = """
            SELECT * FROM doctor_availability
            WHERE doctor_id = ?1
            AND booked = false
            AND (available_date > CURRENT_DATE
            OR (available_date = CURRENT_DATE
            AND start_time > CURRENT_TIME))
            ORDER BY available_date, start_time
            """, nativeQuery = true)
    List<DoctorAvailability> getAvailableSlots(Long doctorId);

    // ?1, ?2, ?3 and ?4 represent the method parameters according to their positions.
    //nativeQuery = true means we are writing actual SQL instead of JPQL.

    @Query(value = """
            SELECT COUNT(*) FROM doctor_availability
            WHERE doctor_id = ?1
            AND available_date = ?2
            AND start_time < ?4
            AND end_time > ?3
            """, nativeQuery = true)
    long checkOverlap(Long doctorId, LocalDate date,
                      LocalTime startTime, LocalTime endTime);

    @Query(value = """
        SELECT * FROM doctor_availability
        WHERE availability_id = ?1
        FOR UPDATE
        """, nativeQuery = true)
    DoctorAvailability getSlotForBooking(Long slotId);
}
/*
    Why use FOR UPDATE?
    -------------------
    Suppose two patients try to book the same slot simultaneously.

    FOR UPDATE locks the selected database record during the transaction so that the second booking request must wait for the first one to finish.

    This is a simple way to prevent double-booking using MySQL.
 */