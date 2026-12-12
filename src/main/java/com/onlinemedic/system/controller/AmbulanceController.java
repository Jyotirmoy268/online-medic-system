package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.AmbulanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AmbulanceController {

    private final AmbulanceService ambulanceService;

    public AmbulanceController(
            AmbulanceService ambulanceService) {

        this.ambulanceService = ambulanceService;
    }

    @GetMapping("/ambulances")
    public String searchAmbulances(
            @RequestParam(defaultValue = "") String city,
            @RequestParam(defaultValue = "") String district,
            @RequestParam(defaultValue = "") String state,
            Model model) {

        model.addAttribute("ambulances",
                ambulanceService.searchAmbulances(
                        city, district, state));

        model.addAttribute("city", city);
        model.addAttribute("district", district);
        model.addAttribute("state", state);

        return "ambulances";
    }
}