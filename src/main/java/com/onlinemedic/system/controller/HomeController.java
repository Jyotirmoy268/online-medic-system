package com.onlinemedic.system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.onlinemedic.system.entity.Patient;
import com.onlinemedic.system.entity.Doctor;
import com.onlinemedic.system.service.PatientService;
import com.onlinemedic.system.service.DoctorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    private final PatientService patientService;
    private final DoctorService doctorService;

    public HomeController(PatientService patientService,
                          DoctorService doctorService) {

        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    @GetMapping("/")
    public String home() {

        return "index";
    }

    @GetMapping("/patient/dashboard")
    public String patientDashboard(
            HttpServletRequest request, Model model) {

        HttpSession session = request.getSession(false);

        Long userId = (Long) session.getAttribute("userId");

        Patient patient = patientService.getPatientById(userId);

        if (patient == null) {

            session.invalidate();

            return "redirect:/patient/login";
        }

        model.addAttribute("name", patient.getName());
        model.addAttribute("email", patient.getEmail());
        model.addAttribute("phone", patient.getPhone());
        model.addAttribute("patientId", patient.getPatientId());
        model.addAttribute("patient", patient);

        return "patient-dashboard";
    }

    @GetMapping("/doctor/dashboard")
    public String doctorDashboard(
            HttpServletRequest request, Model model) {

        HttpSession session = request.getSession(false);

        Long userId = (Long) session.getAttribute("userId");

        Doctor doctor = doctorService.getDoctorById(userId);

        if (doctor == null) {

            session.invalidate();

            return "redirect:/doctor/login";
        }

        model.addAttribute("name", doctor.getName());
        model.addAttribute("email", doctor.getEmail());
        model.addAttribute("phone", doctor.getPhone());
        model.addAttribute("doctorId", doctor.getDoctorId());
        model.addAttribute("specialization", doctor.getSpecialization());
        model.addAttribute("qualification", doctor.getQualification());
        model.addAttribute("experience", doctor.getExperience());
        model.addAttribute("city", doctor.getCity());
        model.addAttribute("district", doctor.getDistrict());
        model.addAttribute("state", doctor.getState());
        model.addAttribute("doctor", doctor);

        return "doctor-dashboard";
    }
}