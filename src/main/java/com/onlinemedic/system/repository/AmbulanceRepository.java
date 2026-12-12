package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AmbulanceRepository
        extends JpaRepository<Ambulance, Long> {

    @Query(value = """
            SELECT * FROM ambulances
            WHERE (?1 = '' OR city = ?1)
            AND (?2 = '' OR district = ?2)
            AND (?3 = '' OR state = ?3)
            ORDER BY available DESC
            """, nativeQuery = true)
    List<Ambulance> searchAmbulances(
            String city, String district, String state);
}