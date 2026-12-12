
package com.onlinemedic.system.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import com.onlinemedic.system.entity.Patient;
import com.onlinemedic.system.service.PatientService;

@Controller
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerPatient(
            @Valid @ModelAttribute Patient patient,
            BindingResult result,
            @RequestParam(defaultValue = "") String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes) { //It allows us to pass data from one request to another during a redirect.

        if (result.hasErrors()) {

            model.addAttribute("nameError",
                    result.getFieldError("name") != null
                            ? result.getFieldError("name").getDefaultMessage() : null);

            model.addAttribute("emailError",
                    result.getFieldError("email") != null
                            ? result.getFieldError("email").getDefaultMessage() : null);

            model.addAttribute("phoneError",
                    result.getFieldError("phone") != null
                            ? result.getFieldError("phone").getDefaultMessage() : null);

            return "register";
        }

        String password = patient.getPassword();

        if (password == null || password.isBlank()
                || password.length() < 8) {

            model.addAttribute("passwordError",
                    "Password must contain at least 8 characters!");

            return "register";
        }
        if (!password.equals(confirmPassword)) {

            model.addAttribute("confirmPasswordError",
                    "Passwords do not match!");

            return "register";
        }
        if (patientService.isEmailRegistered(patient.getEmail())) {

            model.addAttribute("patient", patient);

            model.addAttribute(
                    "emailError",
                    "This email is already registered!"
            );

            return "register";
        }
        patientService.savePatient(patient);

        redirectAttributes.addFlashAttribute( //addFlashAttribute(): stores the message temporarily.
                "successMessage",             //   - The message is available on the redirected request.
                                              //   - After being used, the flash message is removed.
                "Patient registered successfully!"
        );

        return "redirect:/";
    }

    // Display all patients
    @GetMapping("/patients")
    public String viewPatients(Model model) {

        model.addAttribute(
                "patients",
                patientService.getAllPatients()
        );

        return "patients";
    }

    // Open edit page
    @GetMapping("/patients/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            return "redirect:/patients";
        }

        model.addAttribute("patient", patient);

        return "edit-patient";
    }

    // Update patient
    @PostMapping("/patients/update")
    public String updatePatient(
            @Valid @ModelAttribute("patient") Patient patient,
            BindingResult result,
            Model model) {

        if (patient.getPatientId() == null ||
                patientService.getPatientById(patient.getPatientId()) == null) {

            return "redirect:/patients";
        }

        if (result.hasErrors()) {

            result.getFieldErrors().forEach(error ->
                    model.addAttribute(
                            error.getField() + "Error",
                            error.getDefaultMessage()
                    )
            );

            return "edit-patient";
        }

        if (patientService.isEmailUsedByAnotherPatient(
                patient.getEmail(), patient.getPatientId())) {

            model.addAttribute("emailError",
                    "This email is already used by another patient!");

            return "edit-patient";
        }

        patientService.updatePatient(patient);

        return "redirect:/patients";
    }

    // Delete patient
    @PostMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return "redirect:/patients";
    }

    // View Details feature
    @GetMapping("/patients/view/{id}")
    public String viewPatient(@PathVariable Long id, Model model) {

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            return "redirect:/patients";
        }

        model.addAttribute("patient", patient);

        return "patient-details";
    }

    // login
    @GetMapping("/patient/login")
    public String showPatientLoginPage() {

        return "patient-login";
    }

    // login validation
    @PostMapping("/patient/login")
    public String loginPatient(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpServletRequest request) {

        Patient patient = patientService.loginPatient(
                email.trim(), password
        );

        if (patient == null) {

            model.addAttribute("loginError",
                    "Invalid email or password!");

            model.addAttribute("email", email);

            return "patient-login";
        }

        HttpSession oldSession = request.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = request.getSession();

        session.setAttribute("userId", patient.getPatientId());
        session.setAttribute("role", "PATIENT");

        return "redirect:/patient/dashboard";
    }
}
