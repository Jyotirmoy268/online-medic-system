package com.onlinemedic.system.controller;

import com.onlinemedic.system.service.AppointmentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;


    @GetMapping("/admin/login")
    public String showAdminLogin() {

        return "admin-login";
    }

    private final AppointmentService appointmentService;

    public AdminController(
            AppointmentService appointmentService) {

        this.appointmentService = appointmentService;
    }


    @PostMapping("/admin/login")
    public String adminLogin(
            @RequestParam String email,
            @RequestParam String password,
            HttpServletRequest request,
            Model model) {

        if (!adminPassword.isBlank()
                && adminEmail.equals(email)
                && adminPassword.equals(password)) {

            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession();

            session.setAttribute("userId", 1L);
            session.setAttribute("role", "ADMIN");

            return "redirect:/admin/dashboard";
        }

        model.addAttribute("loginError",
                "Invalid email or password!");

        return "admin-login";
    }


    @GetMapping("/admin/dashboard")
    public String adminDashboard() {

        return "admin-dashboard";
    }

    @GetMapping("/admin/appointments")
    public String getAllAppointments(Model model) {

        model.addAttribute("appointments",
                appointmentService.getAllAppointments());

        return "admin-appointments";
    }
}