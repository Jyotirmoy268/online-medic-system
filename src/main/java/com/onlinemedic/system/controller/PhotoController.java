package com.onlinemedic.system.controller;

import com.onlinemedic.system.entity.Patient;
import com.onlinemedic.system.entity.Doctor;

import com.onlinemedic.system.service.PatientService;
import com.onlinemedic.system.service.DoctorService;
import com.onlinemedic.system.service.PhotoService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;

import java.io.IOException;

@Controller
public class PhotoController {

    private final PhotoService photoService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public PhotoController(
            PhotoService photoService,
            PatientService patientService,
            DoctorService doctorService) {

        this.photoService = photoService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }


    // Patient Photo Upload

    @PostMapping("/patient/photo/upload")
    public String uploadPatientPhoto(
            @RequestParam("file") MultipartFile file,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long id = (Long) session.getAttribute("userId");

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            session.invalidate();
            return "redirect:/patient/login";
        }

        try {

            String oldPhoto = patient.getPhoto();

            String filename = photoService.savePhoto(file);

            patientService.updatePhoto(id, filename);

            photoService.deletePhoto(oldPhoto);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Profile photo updated!");

        } catch (IOException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Unable to update photo. Check the image type and size.");

        }

        return "redirect:/patient/dashboard";
    }


    // Doctor Photo Upload

    @PostMapping("/doctor/photo/upload")
    public String uploadDoctorPhoto(
            @RequestParam("file") MultipartFile file,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long id = (Long) session.getAttribute("userId");

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            session.invalidate();
            return "redirect:/doctor/login";
        }

        try {

            String oldPhoto = doctor.getPhoto();

            String filename = photoService.savePhoto(file);

            doctorService.updatePhoto(id, filename);

            photoService.deletePhoto(oldPhoto);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Profile photo updated!");

        } catch (IOException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Unable to update photo. Check the image type and size.");

        }

        return "redirect:/doctor/dashboard";
    }


    // Display Patient Photo

    @GetMapping("/patient/photo")
    @ResponseBody
    public ResponseEntity<Resource> getPatientPhoto(
            HttpSession session) throws IOException {

        Long id = (Long) session.getAttribute("userId");

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        return displayPhoto(patient.getPhoto());
    }


    // Display Doctor Photo

    @GetMapping("/doctor/photo/{id}")
    @ResponseBody
    public ResponseEntity<Resource> getDoctorPhoto(
            @PathVariable Long id) throws IOException {

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return ResponseEntity.notFound().build();
        }

        return displayPhoto(doctor.getPhoto());
    }


    // Common Image Display Method

    private ResponseEntity<Resource> displayPhoto(
            String filename) throws IOException {

        if (filename == null || filename.isBlank()) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(
                photoService.getPhoto(filename).toUri());

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .header("Cache-Control", "no-store")
                .header("X-Content-Type-Options", "nosniff")
                .body(resource);
    }
}