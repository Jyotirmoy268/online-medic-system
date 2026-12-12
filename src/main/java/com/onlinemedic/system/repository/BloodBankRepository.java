package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.BloodBank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BloodBankRepository
        extends JpaRepository<BloodBank, Long> {

    @Query(value = """
            SELECT * FROM blood_banks
            WHERE (?1 = '' OR blood_group = ?1)
            AND (?2 = '' OR city = ?2)
            AND (?3 = '' OR district = ?3)
            AND (?4 = '' OR state = ?4)
            ORDER BY units DESC
            """, nativeQuery = true)
    List<BloodBank> searchBlood(
            String bloodGroup, String city,
            String district, String state);
}