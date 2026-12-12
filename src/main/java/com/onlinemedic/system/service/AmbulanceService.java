package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.Ambulance;
import com.onlinemedic.system.repository.AmbulanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmbulanceService {

    private final AmbulanceRepository ambulanceRepository;

    public AmbulanceService(
            AmbulanceRepository ambulanceRepository) {

        this.ambulanceRepository = ambulanceRepository;
    }

    public List<Ambulance> searchAmbulances(
            String city, String district, String state) {

        return ambulanceRepository.searchAmbulances(
                city.trim(), district.trim(), state.trim());
    }

    public List<Ambulance> getAllAmbulances() {
        return ambulanceRepository.findAll();
    }

    public Ambulance getAmbulanceById(Long id) {
        return ambulanceRepository.findById(id).orElse(null);
    }

    public void saveAmbulance(Ambulance ambulance) {
        ambulanceRepository.save(ambulance);
    }

    public void deleteAmbulance(Long id) {
        ambulanceRepository.deleteById(id);
    }
}