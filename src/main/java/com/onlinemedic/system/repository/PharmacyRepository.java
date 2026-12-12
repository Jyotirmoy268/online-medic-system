package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.Pharmacy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PharmacyRepository
        extends JpaRepository<Pharmacy, Long> {

    @Query(value = """
            SELECT * FROM pharmacies
            WHERE (?1 = '' OR medicine_name LIKE CONCAT('%', ?1, '%'))
            AND (?2 = '' OR city = ?2)
            AND (?3 = '' OR district = ?3)
            AND (?4 = '' OR state = ?4)
            ORDER BY stock DESC
            """, nativeQuery = true)
    List<Pharmacy> searchPharmacies(
            String medicineName, String city,
            String district, String state);
}