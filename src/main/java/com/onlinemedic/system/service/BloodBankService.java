package com.onlinemedic.system.service;

import com.onlinemedic.system.entity.BloodBank;
import com.onlinemedic.system.repository.BloodBankRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodBankService {

    private final BloodBankRepository bloodBankRepository;

    public BloodBankService(
            BloodBankRepository bloodBankRepository) {

        this.bloodBankRepository = bloodBankRepository;
    }

    public List<BloodBank> searchBlood(
            String bloodGroup, String city,
            String district, String state) {

        return bloodBankRepository.searchBlood(
                bloodGroup.trim(), city.trim(),
                district.trim(), state.trim());
    }

    public List<BloodBank> getAllBloodBanks() {
        return bloodBankRepository.findAll();
    }

    public BloodBank getBloodBankById(Long id) {
        return bloodBankRepository.findById(id).orElse(null);
    }

    public void saveBloodBank(BloodBank bloodBank) {
        bloodBankRepository.save(bloodBank);
    }

    public void deleteBloodBank(Long id) {
        bloodBankRepository.deleteById(id);
    }
}