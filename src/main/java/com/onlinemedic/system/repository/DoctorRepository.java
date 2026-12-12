package com.onlinemedic.system.repository;

import com.onlinemedic.system.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndDoctorIdNot(String email, Long doctorId);

    Doctor findByEmail(String email);

    @Query(value = """
       SELECT d FROM Doctor d
       WHERE (:name = '' OR LOWER(d.name)
              LIKE LOWER(CONCAT('%', :name, '%')))
              AND (:specialization = '' OR LOWER(d.specialization)
                  LIKE LOWER(CONCAT('%', :specialization, '%')))
              AND (:city = '' OR LOWER(d.city) = LOWER(:city))
              AND (:district = '' OR LOWER(d.district) = LOWER(:district))
              AND (:state = '' OR LOWER(d.state) = LOWER(:state))
       """)
    List<Doctor> searchDoctors(
            @Param("name") String name,
            @Param("specialization") String specialization,
            @Param("city") String city,
            @Param("district") String district,
            @Param("state") String state
    );
}

/* notes
        1. :city = '' -> Ignores the city filter if empty
        2. LOWER() -> Makes searching case-insensitive
        3. @Query -> Defines a custom JPQL query
        4. @Param -> Connects method parameters to query parameters
 */
