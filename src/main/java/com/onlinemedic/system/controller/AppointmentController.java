package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.AppointmentService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(
            AppointmentService appointmentService) {

        this.appointmentService = appointmentService;
    }

    @PostMapping("/patient/appointment/book/{slotId}")
    public String bookAppointment(
            @PathVariable Long slotId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long patientId = (Long) session.getAttribute("userId");

        String result = appointmentService.bookAppointment(
                patientId, slotId);

        if (result.equals("success")) {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Appointment booked successfully!");

        } else {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", result);
        }

        return "redirect:/patient/dashboard";
    }

    // Patient appointment history
    @GetMapping("/patient/appointments")
    public String patientAppointments(HttpSession session, Model model) {

        Long patientId = (Long) session.getAttribute("userId");

        model.addAttribute("appointments",
                appointmentService.getPatientAppointments(patientId));

        return "patient-appointments";
    }


    // Doctor appointment list
    @GetMapping("/doctor/appointments")
    public String doctorAppointments(HttpSession session, Model model) {

        Long doctorId = (Long) session.getAttribute("userId");

        model.addAttribute("appointments",
                appointmentService.getDoctorAppointments(doctorId));

        return "doctor-appointments";
    }


    // Complete appointment
    @PostMapping("/doctor/appointments/complete/{id}")
    public String completeAppointment(
            @PathVariable Long id,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long doctorId = (Long) session.getAttribute("userId");

        String result = appointmentService
                .completeAppointment(id, doctorId);

        if (result.equals("success")) {

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Appointment completed!");

        } else {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", result);
        }

        return "redirect:/doctor/appointments";
    }
}