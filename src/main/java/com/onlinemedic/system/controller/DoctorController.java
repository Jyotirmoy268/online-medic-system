
package com.onlinemedic.system.controller;

import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.onlinemedic.system.entity.Doctor;
import com.onlinemedic.system.service.DoctorService;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Show doctor registration page
    @GetMapping("/doctor/register")
    public String showDoctorRegistrationPage() {
        return "doctor-register";
    }

    // Save doctor
    @PostMapping("/doctor/register")
    public String registerDoctor(
            @Valid @ModelAttribute("doctor") Doctor doctor,
            BindingResult result,
            @RequestParam(defaultValue = "") String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {

            result.getFieldErrors().forEach(error ->
                    model.addAttribute(
                            error.getField() + "Error",
                            error.getDefaultMessage()
                    )
            );

            return "doctor-register";
        }

        String password = doctor.getPassword();

        if (password == null || password.isBlank()
                || password.length() < 8) {

            model.addAttribute("passwordError",
                    "Password must contain at least 8 characters!");

            return "doctor-register";
        }

        if (!password.equals(confirmPassword)) {

            model.addAttribute("confirmPasswordError",
                    "Passwords do not match!");

            return "doctor-register";
        }

        if (doctorService.isEmailRegistered(doctor.getEmail())) {

            model.addAttribute("emailError",
                    "This email is already registered!");

            return "doctor-register";
        }

        doctor.setDoctorId(null);

        doctorService.saveDoctor(doctor);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Doctor registered successfully!"
        );

        return "redirect:/";
    }

    // Show all doctors
    @GetMapping("/doctors")
    public String viewDoctors(Model model) {

        model.addAttribute("doctors", doctorService.getAllDoctors());

        return "doctors";
    }

    // view individual doctors
    @GetMapping("/doctors/view/{id}")
    public String viewDoctor(@PathVariable Long id, Model model) {

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return "redirect:/doctors";
        }

        model.addAttribute("doctor", doctor);

        return "doctor-details";
    }

    // edit doctor
    @GetMapping("/doctors/edit/{id}")
    public String editDoctor(@PathVariable Long id, Model model) {

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return "redirect:/doctors";
        }

        model.addAttribute("doctor", doctor);

        return "edit-doctor";
    }

    //update doctor
    @PostMapping("/doctors/update")
    public String updateDoctor(
            @Valid @ModelAttribute Doctor doctor,
            BindingResult result,
            Model model) {

        if (doctor.getDoctorId() == null ||
                doctorService.getDoctorById(doctor.getDoctorId()) == null) {
            return "redirect:/doctors";
        }
        if (result.hasErrors()) {

            result.getFieldErrors().forEach(error ->
                    model.addAttribute(
                            error.getField() + "Error",
                            error.getDefaultMessage()
                    )
            );

            return "edit-doctor";
        }
        if (doctorService.isEmailUsedByAnotherDoctor(
                doctor.getEmail(), doctor.getDoctorId())) {

            model.addAttribute("emailError",
                    "This email is already used by another doctor!");

            return "edit-doctor";
        }
        doctorService.updateDoctor(doctor);

        return "redirect:/doctors";
    }

    // delete doctor
    @PostMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return "redirect:/doctors";
    }

    @GetMapping("/doctors/search")
    public String searchDoctors(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String specialization,
            @RequestParam(defaultValue = "") String city,
            @RequestParam(defaultValue = "") String district,
            @RequestParam(defaultValue = "") String state,
            Model model) {

        model.addAttribute("doctors",
                doctorService.searchDoctors(
                        name,
                        specialization,
                        city,
                        district,
                        state
                ));

        model.addAttribute("name", name);
        model.addAttribute("specialization", specialization);
        model.addAttribute("city", city);
        model.addAttribute("district", district);
        model.addAttribute("state", state);

        return "find-doctors";
    }

    //login
    @GetMapping("/doctor/login")
    public String showDoctorLoginPage() {

        return "doctor-login";
    }
    @PostMapping("/doctor/login")
    public String loginDoctor(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpServletRequest request) {

        Doctor doctor = doctorService.loginDoctor(
                email.trim(), password
        );

        if (doctor == null) {

            model.addAttribute("loginError",
                    "Invalid email or password!");

            model.addAttribute("email", email);

            return "doctor-login";
        }

        HttpSession oldSession = request.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = request.getSession();

        session.setAttribute("userId", doctor.getDoctorId());
        session.setAttribute("role", "DOCTOR");

        return "redirect:/doctor/dashboard";
    }
}
