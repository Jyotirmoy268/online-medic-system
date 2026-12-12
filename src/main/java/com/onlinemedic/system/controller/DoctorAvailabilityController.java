package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.DoctorAvailabilityService;

import com.onlinemedic.system.service.DoctorService;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class DoctorAvailabilityController {

    private final DoctorAvailabilityService availabilityService;
    private final DoctorService doctorService;

    public DoctorAvailabilityController(
            DoctorAvailabilityService availabilityService,
            DoctorService doctorService) {

        this.availabilityService = availabilityService;
        this.doctorService = doctorService;
    }

    // Display availability slots
    @GetMapping("/doctor/availability")
    public String showAvailability(HttpSession session, Model model) {

        Long doctorId = (Long) session.getAttribute("userId");

        model.addAttribute("slots",
                availabilityService.getSlots(doctorId));

        return "doctor-availability";
    }

    // Add a new slot
    @PostMapping("/doctor/availability/add")
    public String addSlot(
            @RequestParam LocalDate date,
            @RequestParam LocalTime startTime,
            @RequestParam LocalTime endTime,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long doctorId = (Long) session.getAttribute("userId");

        String result = availabilityService.addSlot(
                doctorId, date, startTime, endTime);

        if (result.equals("success")) {
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Slot added successfully!");
        } else {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", result);
        }

        return "redirect:/doctor/availability";
    }

    // Delete a slot
    @PostMapping("/doctor/availability/delete/{id}")
    public String deleteSlot(
            @PathVariable Long id,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long doctorId = (Long) session.getAttribute("userId");

        String result = availabilityService.deleteSlot(id, doctorId);

        if (result.equals("success")) {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Slot deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", result);
        }

        return "redirect:/doctor/availability";
    }

    @GetMapping("/patient/availability/{id}")
    public String viewAvailableSlots(@PathVariable Long id, Model model) {

        model.addAttribute("doctor", doctorService.getDoctorById(id));

        model.addAttribute("slots",availabilityService.getAvailableSlots(id));

        return "available-slots";
    }
}