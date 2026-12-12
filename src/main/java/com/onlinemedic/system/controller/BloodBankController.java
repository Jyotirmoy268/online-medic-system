package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.BloodBankService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BloodBankController {

    private final BloodBankService bloodBankService;

    public BloodBankController(
            BloodBankService bloodBankService) {

        this.bloodBankService = bloodBankService;
    }

    @GetMapping("/blood-banks")
    public String searchBlood(
            @RequestParam(defaultValue = "") String bloodGroup,
            @RequestParam(defaultValue = "") String city,
            @RequestParam(defaultValue = "") String district,
            @RequestParam(defaultValue = "") String state,
            Model model) {

        model.addAttribute("bloodBanks",
                bloodBankService.searchBlood(
                        bloodGroup, city, district, state));

        model.addAttribute("bloodGroup", bloodGroup);
        model.addAttribute("city", city);
        model.addAttribute("district", district);
        model.addAttribute("state", state);

        return "blood-banks";
    }
}
