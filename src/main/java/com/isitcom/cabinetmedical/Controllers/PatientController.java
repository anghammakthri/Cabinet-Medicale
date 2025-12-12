package com.isitcom.cabinetmedical.Controllers;

import com.isitcom.cabinetmedical.Services.FileStorageService;
import com.isitcom.cabinetmedical.Services.PatientService;
import com.isitcom.cabinetmedical.entities.Patient;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

@Controller
@RequestMapping("/patients")

public class PatientController {

    private final PatientService patientService;
    private final FileStorageService fileStorageService;

    public PatientController(PatientService patientService, FileStorageService fileStorageService) {
        this.patientService = patientService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public String listPatients(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("patients", patientService.searchPatients(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("patients", patientService.getAllPatients());
        }
        return "patients/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patients/form";
    }

    @PostMapping("/nouveau")
    public String createPatient(@Valid @ModelAttribute Patient patient, BindingResult result, @RequestParam(value = "photoFile", required = false) MultipartFile photoFile, RedirectAttributes redirectAttributes, Model model) {
        System.out.println("Tentative de création d'un patient");
        if (result.hasErrors()) {
            System.out.println("Erreurs de validation : " + result.getAllErrors());
            return "patients/form";
        }
        if (photoFile != null && !photoFile.isEmpty()) {
            System.out.println("Fichier reçu : " + photoFile.getOriginalFilename());
            System.out.println("Taille : " + photoFile.getSize() + " bytes");
            System.out.println("Type : " + photoFile.getContentType());
            if (!fileStorageService.isImageFile(photoFile)) {
                System.err.println("Le fichier n'est pas une image valide");
                model.addAttribute("error", "Le fichier doit être une image (JPG, PNG, GIF, WebP)");
                return "patients/form";
            }

            try {
                String photoUrl = fileStorageService.storeFile(photoFile, "patients");
                patient.setPhotoUrl(photoUrl);
                System.out.println("Photo enregistrée : " + photoUrl);
            } catch (IOException e) {
                System.err.println("Erreur lors de l'upload : " + e.getMessage());
                e.printStackTrace();
                model.addAttribute("error", "Erreur lors de l'upload de la photo : " + e.getMessage());
                return "patients/form";
            }
        } else {
            System.out.println("Aucun fichier uploadé, utilisation de l'avatar par défaut");
        }
        patientService.savePatient(patient);
        System.out.println("Patient créé avec succès : " + patient.getNomComplet());
        redirectAttributes.addFlashAttribute("success", "Patient ajouté avec succès!");
        return "redirect:/patients";
    }

    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id, Model model) {
        Patient patient = patientService.getPatientById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient invalide: " + id));
        model.addAttribute("patient", patient);
        return "patients/form";
    }

    @PostMapping("/{id}/modifier")
    public String updatePatient(@PathVariable Long id, @Valid @ModelAttribute Patient patient, BindingResult result, @RequestParam(value = "photoFile", required = false) MultipartFile photoFile, @RequestParam(value = "deletePhoto", required = false) boolean deletePhoto, RedirectAttributes redirectAttributes, Model model) {
        System.out.println("Tentative de modification du patient #" + id);
        if (result.hasErrors()) {
            System.out.println("Erreurs de validation : " + result.getAllErrors());
            return "patients/form";
        }
        Patient existingPatient = patientService.getPatientById(id).orElseThrow(() -> new IllegalArgumentException("Patient invalide: " + id));
        if (deletePhoto && existingPatient.getPhotoUrl() != null) {
            System.out.println("🗑Suppression de la photo demandée");
            fileStorageService.deleteFile(existingPatient.getPhotoUrl());
            patient.setPhotoUrl(null);
        } else {
            patient.setPhotoUrl(existingPatient.getPhotoUrl());
        }
        if (photoFile != null && !photoFile.isEmpty()) {
            System.out.println("Nouveau fichier reçu : " + photoFile.getOriginalFilename());
            System.out.println("Taille : " + photoFile.getSize() + " bytes");

            if (!fileStorageService.isImageFile(photoFile)) {
                System.err.println("Le fichier n'est pas une image valide");
                model.addAttribute("error", "Le fichier doit être une image (JPG, PNG, GIF, WebP)");
                return "patients/form";
            }

            try {
                if (existingPatient.getPhotoUrl() != null) {
                    System.out.println("🗑️ Suppression de l'ancienne photo");
                    fileStorageService.deleteFile(existingPatient.getPhotoUrl());
                }
                String photoUrl = fileStorageService.storeFile(photoFile, "patients");
                patient.setPhotoUrl(photoUrl);
                System.out.println("Nouvelle photo enregistrée : " + photoUrl);
            } catch (IOException e) {
                System.err.println("Erreur lors de l'upload : " + e.getMessage());
                e.printStackTrace();
                model.addAttribute("error", "Erreur lors de l'upload de la photo : " + e.getMessage());
                return "patients/form";
            }
        }

        patient.setId(id);
        patientService.savePatient(patient);
        System.out.println("Patient modifié avec succès : " + patient.getNomComplet());
        redirectAttributes.addFlashAttribute("success", "Patient modifié avec succès!");
        return "redirect:/patients";
    }

    @GetMapping("/{id}/supprimer")
    public String deletePatient(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Patient patient = patientService.getPatientById(id).orElseThrow(() -> new IllegalArgumentException("Patient invalide: " + id));
        if (patient.getPhotoUrl() != null) {
            fileStorageService.deleteFile(patient.getPhotoUrl());
        }
        patientService.deletePatient(id);
        redirectAttributes.addFlashAttribute("success", "Patient supprimé avec succès!");
        return "redirect:/patients";
    }

    @GetMapping("/{id}")
    public String viewPatient(@PathVariable Long id, Model model) {
        Patient patient = patientService.getPatientById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient invalide: " + id));
        model.addAttribute("patient", patient);
        return "patients/view";
    }
}
