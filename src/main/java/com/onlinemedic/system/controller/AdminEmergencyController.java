package com.onlinemedic.system.controller;

import com.onlinemedic.system.entity.Ambulance;
import com.onlinemedic.system.entity.BloodBank;
import com.onlinemedic.system.entity.Pharmacy;

import com.onlinemedic.system.service.AmbulanceService;
import com.onlinemedic.system.service.BloodBankService;
import com.onlinemedic.system.service.PharmacyService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Controller
@RequestMapping("/admin")
public class AdminEmergencyController {

    private final AmbulanceService ambulanceService;
    private final BloodBankService bloodBankService;
    private final PharmacyService pharmacyService;

    public AdminEmergencyController(
            AmbulanceService ambulanceService,
            BloodBankService bloodBankService,
            PharmacyService pharmacyService) {

        this.ambulanceService = ambulanceService;
        this.bloodBankService = bloodBankService;
        this.pharmacyService = pharmacyService;
    }


    // ================= AMBULANCE =================

    @GetMapping("/ambulances")
    public String getAmbulances(Model model) {

        model.addAttribute("ambulances",
                ambulanceService.getAllAmbulances());

        return "admin-ambulances";
    }


    @GetMapping("/ambulances/add")
    public String addAmbulance(Model model) {

        model.addAttribute("ambulance", new Ambulance());

        return "ambulance-form";
    }


    @GetMapping("/ambulances/edit/{id}")
    public String editAmbulance(
            @PathVariable Long id, Model model) {

        Ambulance ambulance =
                ambulanceService.getAmbulanceById(id);

        if (ambulance == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        model.addAttribute("ambulance", ambulance);

        return "ambulance-form";
    }


    @PostMapping("/ambulances/save")
    public String saveAmbulance(
            @ModelAttribute Ambulance ambulance,
            RedirectAttributes redirectAttributes) {

        ambulanceService.saveAmbulance(ambulance);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Ambulance saved successfully!");

        return "redirect:/admin/ambulances";
    }


    @PostMapping("/ambulances/delete/{id}")
    public String deleteAmbulance(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        ambulanceService.deleteAmbulance(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Ambulance deleted successfully!");

        return "redirect:/admin/ambulances";
    }


    // ================= BLOOD BANK =================

    @GetMapping("/blood-banks")
    public String getBloodBanks(Model model) {

        model.addAttribute("bloodBanks",
                bloodBankService.getAllBloodBanks());

        return "admin-blood-banks";
    }


    @GetMapping("/blood-banks/add")
    public String addBloodBank(Model model) {

        model.addAttribute("bloodBank", new BloodBank());

        return "blood-bank-form";
    }


    @GetMapping("/blood-banks/edit/{id}")
    public String editBloodBank(
            @PathVariable Long id, Model model) {

        BloodBank bloodBank =
                bloodBankService.getBloodBankById(id);

        if (bloodBank == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        model.addAttribute("bloodBank", bloodBank);

        return "blood-bank-form";
    }


    @PostMapping("/blood-banks/save")
    public String saveBloodBank(
            @ModelAttribute BloodBank bloodBank,
            RedirectAttributes redirectAttributes) {

        if (bloodBank.getUnits() < 0) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Blood units cannot be negative!");

            return "redirect:/admin/blood-banks";
        }

        bloodBankService.saveBloodBank(bloodBank);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Blood bank saved successfully!");

        return "redirect:/admin/blood-banks";
    }


    @PostMapping("/blood-banks/delete/{id}")
    public String deleteBloodBank(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        bloodBankService.deleteBloodBank(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Blood bank deleted successfully!");

        return "redirect:/admin/blood-banks";
    }


    // ================= PHARMACY =================

    @GetMapping("/pharmacies")
    public String getPharmacies(Model model) {

        model.addAttribute("pharmacies",
                pharmacyService.getAllPharmacies());

        return "admin-pharmacies";
    }


    @GetMapping("/pharmacies/add")
    public String addPharmacy(Model model) {

        model.addAttribute("pharmacy", new Pharmacy());

        return "pharmacy-form";
    }


    @GetMapping("/pharmacies/edit/{id}")
    public String editPharmacy(
            @PathVariable Long id, Model model) {

        Pharmacy pharmacy =
                pharmacyService.getPharmacyById(id);

        if (pharmacy == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        model.addAttribute("pharmacy", pharmacy);

        return "pharmacy-form";
    }


    @PostMapping("/pharmacies/save")
    public String savePharmacy(
            @ModelAttribute Pharmacy pharmacy,
            RedirectAttributes redirectAttributes) {

        if (pharmacy.getStock() < 0
                || pharmacy.getPrice() == null
                || pharmacy.getPrice().signum() < 0) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Invalid price or stock!");

            return "redirect:/admin/pharmacies";
        }

        pharmacyService.savePharmacy(pharmacy);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Pharmacy saved successfully!");

        return "redirect:/admin/pharmacies";
    }


    @PostMapping("/pharmacies/delete/{id}")
    public String deletePharmacy(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        pharmacyService.deletePharmacy(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Pharmacy deleted successfully!");

        return "redirect:/admin/pharmacies";
    }
}