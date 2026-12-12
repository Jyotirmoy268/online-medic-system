package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.PharmacyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PharmacyController {

    private final PharmacyService pharmacyService;

    public PharmacyController(
            PharmacyService pharmacyService) {

        this.pharmacyService = pharmacyService;
    }

    @GetMapping("/pharmacies")
    public String searchPharmacies(
            @RequestParam(defaultValue = "") String medicineName,
            @RequestParam(defaultValue = "") String city,
            @RequestParam(defaultValue = "") String district,
            @RequestParam(defaultValue = "") String state,
            Model model) {

        model.addAttribute("pharmacies",
                pharmacyService.searchPharmacies(
                        medicineName, city, district, state));

        model.addAttribute("medicineName", medicineName);
        model.addAttribute("city", city);
        model.addAttribute("district", district);
        model.addAttribute("state", state);

        return "pharmacies";
    }
}