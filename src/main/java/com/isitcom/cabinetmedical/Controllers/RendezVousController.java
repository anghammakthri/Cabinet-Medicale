package com.isitcom.cabinetmedical.Controllers;

import com.isitcom.cabinetmedical.Services.MedecinService;
import com.isitcom.cabinetmedical.Services.PatientService;
import com.isitcom.cabinetmedical.Services.RendezVousService;
import com.isitcom.cabinetmedical.entities.RendezVous;
import com.isitcom.cabinetmedical.entities.StatutRendezVous;
import jakarta.validation.Valid;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rendez-vous")
public class RendezVousController {
    private final RendezVousService rendezVousService;
    private final PatientService patientService;
    private final MedecinService medecinService;

    public RendezVousController(RendezVousService rendezVousService, PatientService patientService, MedecinService medecinService) {
        this.rendezVousService = rendezVousService;
        this.patientService = patientService;
        this.medecinService = medecinService;
    }
    @GetMapping("/nouveau")
    public String showCreateForm(Model model){
        model.addAttribute("rendezVous", new RendezVous());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("medecins", medecinService.getAllMedecins());
        model.addAttribute("statuts", StatutRendezVous.values());
        return "rendez-vous/form";
    }
    @PostMapping("/nouveau")
    public String createRendezVous(@Valid @ModelAttribute RendezVous rendezVous , BindingResult result , Model model , RedirectAttributes redirectAttributes){
        if (result.hasErrors()) {
            model.addAttribute("patients", patientService.getAllPatients());
            model.addAttribute("medecins", medecinService.getAllMedecins());
            model.addAttribute("statuts", StatutRendezVous.values());
            return "rendez-vous/form";
        }
        rendezVousService.saveRendezVous(rendezVous);
        redirectAttributes.addFlashAttribute("success", "Rendez-vous créé avec succès!");
        return "redirect:/rendez-vous";
    }
    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id , Model model){
        RendezVous rendezVous=rendezVousService.getRendezVousById(id).orElseThrow(()->new IllegalArgumentException("Rendez-vous invalide: "+id));
        model.addAttribute("rendezVous", rendezVous);
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("medecins", medecinService.getAllMedecins());
        model.addAttribute("statuts", StatutRendezVous.values());
        return "rendez-vous/form";
    }
    @PostMapping("/{id}/modifier")
    public String updateRendezVous(@PathVariable Long id, @Valid @ModelAttribute RendezVous rendezVous, BindingResult result, Model model,RedirectAttributes redirectAttributes){
        if (result.hasErrors()) {
            model.addAttribute("patients", patientService.getAllPatients());
            model.addAttribute("medecins", medecinService.getAllMedecins());
            model.addAttribute("statuts", StatutRendezVous.values());
            return "rendez-vous/form";
        }
        rendezVous.setId(id);
        rendezVousService.saveRendezVous(rendezVous);
        redirectAttributes.addFlashAttribute("success", "Rendez-vous modifié avec succès!");
        return "redirect:/rendez-vous";
    }
    @GetMapping("/{id}/supprimer")
    public String deleteRendezVous(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        rendezVousService.deleteRendezVous(id);
        redirectAttributes.addFlashAttribute("success", "Rendez-vous supprimé avec succès!");
        return "redirect:/rendez-vous";
    }
    @GetMapping
    public String listRendezVous(Model model) {
        var liste = rendezVousService.getAllRendezVous();
        long nbPlanifie = liste.stream().filter(r -> r.getStatut() == StatutRendezVous.PLANIFIE).count();
        long nbConfirme = liste.stream().filter(r -> r.getStatut() == StatutRendezVous.CONFIRME).count();
        long nbTermine = liste.stream().filter(r -> r.getStatut() == StatutRendezVous.TERMINE).count();
        long nbAnnule = liste.stream().filter(r -> r.getStatut() == StatutRendezVous.ANNULE).count();
        model.addAttribute("rendezVous", liste);
        model.addAttribute("nbPlanifie", nbPlanifie);
        model.addAttribute("nbConfirme", nbConfirme);
        model.addAttribute("nbTermine", nbTermine);
        model.addAttribute("nbAnnule", nbAnnule);

        return "rendez-vous/list";
    }

}
