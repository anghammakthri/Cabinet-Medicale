package com.isitcom.cabinetmedical.Controllers;

import com.isitcom.cabinetmedical.Services.FileStorageService;
import com.isitcom.cabinetmedical.Services.MedecinService;
import com.isitcom.cabinetmedical.entities.Medecin;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

@Controller
@RequestMapping("/medecins")
public class MedecinController {
    private final MedecinService medecinService;
    private final FileStorageService fileStorageService;

    public MedecinController(MedecinService medecinService, FileStorageService fileStorageService) {
        this.medecinService = medecinService;
        this.fileStorageService = fileStorageService;
    }
    @GetMapping
    public String listMedecins(@RequestParam(required = false) String specialite, Model model) {
        if (specialite != null && !specialite.isEmpty()) {
            model.addAttribute("medecins", medecinService.searchBySpecialite(specialite));
            model.addAttribute("specialite", specialite);
        } else {
            model.addAttribute("medecins", medecinService.getAllMedecins());
        }
        return "medecins/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("medecin", new Medecin());
        return "medecins/form";
    }

    @PostMapping("/nouveau")
    public String createMedecin(@Valid @ModelAttribute Medecin medecin, BindingResult result, @RequestParam(value = "photoFile", required = false) MultipartFile photoFile, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            return "medecins/form";
        }
        if (photoFile != null && !photoFile.isEmpty()) {
            if (!fileStorageService.isImageFile(photoFile)) {
                model.addAttribute("error", "Le fichier doit être une image");
                return "medecins/form";
            }
            try {
                String photoUrl = fileStorageService.storeFile(photoFile, "medecins");
                medecin.setPhotoUrl(photoUrl);
            } catch (IOException e) {
                model.addAttribute("error", "Erreur lors de l'upload de la photo");
                return "medecins/form";
            }
        }
        medecinService.saveMedecin(medecin);
        redirectAttributes.addFlashAttribute("success", "Médecin ajouté avec succès!");
        return "redirect:/medecins";
    }

    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id, Model model) {
        Medecin medecin = medecinService.getMedecinById(id).orElseThrow(() -> new IllegalArgumentException("Médecin invalide: " + id));
        model.addAttribute("medecin", medecin);
        return "medecins/form";
    }

    @PostMapping("/{id}/modifier")
    public String updateMedecin(@PathVariable Long id, @Valid @ModelAttribute Medecin medecin, BindingResult result, @RequestParam(value = "photoFile", required = false) MultipartFile photoFile, @RequestParam(value = "deletePhoto", required = false) boolean deletePhoto, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            return "medecins/form";
        }
        Medecin existingMedecin = medecinService.getMedecinById(id).orElseThrow(() -> new IllegalArgumentException("Médecin invalide: " + id));
        if (deletePhoto && existingMedecin.getPhotoUrl() != null) {
            fileStorageService.deleteFile(existingMedecin.getPhotoUrl());
            medecin.setPhotoUrl(null);
        } else {
            medecin.setPhotoUrl(existingMedecin.getPhotoUrl());
        }
        if (photoFile != null && !photoFile.isEmpty()) {
            if (!fileStorageService.isImageFile(photoFile)) {
                model.addAttribute("error", "Le fichier doit être une image");
                return "medecins/form";
            }
            try {
                if (existingMedecin.getPhotoUrl() != null) {
                    fileStorageService.deleteFile(existingMedecin.getPhotoUrl());
                }
                String photoUrl = fileStorageService.storeFile(photoFile, "medecins");
                medecin.setPhotoUrl(photoUrl);
            } catch (IOException e) {
                model.addAttribute("error", "Erreur lors de l'upload de la photo");
                return "medecins/form";
            }
        }
        medecin.setId(id);
        medecinService.saveMedecin(medecin);
        redirectAttributes.addFlashAttribute("success", "Médecin modifié avec succès!");
        return "redirect:/medecins";
    }

    @GetMapping("/{id}/supprimer")
    public String deleteMedecin(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Medecin medecin = medecinService.getMedecinById(id).orElseThrow(() -> new IllegalArgumentException("Médecin invalide: " + id));
        if (medecin.getPhotoUrl() != null) {
            fileStorageService.deleteFile(medecin.getPhotoUrl());
        }
        medecinService.deleteMedecin(id);
        redirectAttributes.addFlashAttribute("success", "Médecin supprimé avec succès!");
        return "redirect:/medecins";
    }
    @GetMapping("/{id}")
    public String viewMedecin(@PathVariable Long id, Model model) {
        Medecin medecin = medecinService.getMedecinById(id).orElseThrow(() -> new IllegalArgumentException("Médecin invalide: " + id));
        model.addAttribute("medecin", medecin);
        return "medecins/view";
    }
}
