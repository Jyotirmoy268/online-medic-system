package com.onlinemedic.system.controller;

import com.onlinemedic.system.entity.*;
import com.onlinemedic.system.service.PrescriptionService;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(
            PrescriptionService prescriptionService) {

        this.prescriptionService = prescriptionService;
    }

    // Open prescription form
    @GetMapping("/doctor/prescription/{id}")
    public String showPrescription(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        Long doctorId = (Long) session.getAttribute("userId");

        Appointment appointment =
                prescriptionService.getAppointment(id);

        if (appointment == null ||
                !appointment.getAvailability().getDoctor()
                        .getDoctorId().equals(doctorId) ||
                !"COMPLETED".equals(appointment.getStatus())) {

            return "redirect:/doctor/appointments";
        }

        model.addAttribute("appointment", appointment);
        model.addAttribute("prescription",
                prescriptionService.getPrescription(id));

        return "write-prescription";
    }


    // Save prescription
    @PostMapping("/doctor/prescription/save")
    public String savePrescription(
            @RequestParam Long appointmentId,
            @RequestParam String diagnosis,
            @RequestParam String medicines,
            @RequestParam String advice,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long doctorId = (Long) session.getAttribute("userId");

        String result = prescriptionService.savePrescription(
                appointmentId, doctorId,
                diagnosis, medicines, advice);

        if (result.equals("success")) {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Prescription saved successfully!");

        } else {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", result);
        }

        return "redirect:/doctor/appointments";
    }


    // Download prescription PDF
    @GetMapping("/patient/prescription/download/{id}")
    public void downloadPrescription(
            @PathVariable Long id,
            HttpSession session,
            HttpServletResponse response) throws Exception {

        Long patientId = (Long) session.getAttribute("userId");

        Prescription prescription =
                prescriptionService.getPrescription(id);

        if (prescription == null) {
            response.sendError(404, "Prescription not available!");
            return;
        }

        Appointment appointment = prescription.getAppointment();

        if (!appointment.getPatient().getPatientId()
                .equals(patientId)) {

            response.sendError(403, "Access denied!");
            return;
        }

        Doctor doctor = appointment.getAvailability().getDoctor();
        Patient patient = appointment.getPatient();

        response.setContentType("application/pdf");

        response.setHeader("Content-Disposition",
                "attachment; filename=prescription-" + id + ".pdf");

        Document document = new Document();

        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        Font heading = new Font(Font.HELVETICA, 20, Font.BOLD);

        document.add(new Paragraph("Online Medic System", heading));
        document.add(new Paragraph("Medical Prescription"));

        document.add(new Paragraph(" "));

        document.add(new Paragraph("Doctor: " + doctor.getName()));
        document.add(new Paragraph("Specialization: "
                + doctor.getSpecialization()));

        document.add(new Paragraph("Patient: " + patient.getName()));

        document.add(new Paragraph("Appointment Date: "
                + appointment.getAvailability().getAvailableDate()));

        document.add(new Paragraph(" "));

        document.add(new Paragraph("Diagnosis:"));
        document.add(new Paragraph(prescription.getDiagnosis()));

        document.add(new Paragraph(" "));

        document.add(new Paragraph("Medicines:"));
        document.add(new Paragraph(prescription.getMedicines()));

        document.add(new Paragraph(" "));

        document.add(new Paragraph("Advice:"));
        document.add(new Paragraph(prescription.getAdvice()));

        document.close();
    }
}