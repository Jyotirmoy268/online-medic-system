package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.Pharmacy;
import com.onlinemedic.system.repository.PharmacyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PharmacyService {

    private final PharmacyRepository pharmacyRepository;

    public PharmacyService(
            PharmacyRepository pharmacyRepository) {

        this.pharmacyRepository = pharmacyRepository;
    }

    public List<Pharmacy> searchPharmacies(
            String medicineName, String city,
            String district, String state) {

        return pharmacyRepository.searchPharmacies(
                medicineName.trim(), city.trim(),
                district.trim(), state.trim());
    }

    public List<Pharmacy> getAllPharmacies() {
        return pharmacyRepository.findAll();
    }

    public Pharmacy getPharmacyById(Long id) {
        return pharmacyRepository.findById(id).orElse(null);
    }

    public void savePharmacy(Pharmacy pharmacy) {
        pharmacyRepository.save(pharmacy);
    }

    public void deletePharmacy(Long id) {
        pharmacyRepository.deleteById(id);
    }
}