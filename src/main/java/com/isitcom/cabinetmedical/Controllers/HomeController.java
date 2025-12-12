package com.isitcom.cabinetmedical.Controllers;
import com.isitcom.cabinetmedical.Services.MedecinService;
import com.isitcom.cabinetmedical.Services.PatientService;
import com.isitcom.cabinetmedical.Services.RendezVousService;
import com.isitcom.cabinetmedical.entities.StatutRendezVous;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final PatientService patientService;
    private final MedecinService medecinService;
    private final RendezVousService rendezVousService;

    public HomeController(PatientService patientService, MedecinService medecinService, RendezVousService rendezVousService) {
        this.patientService = patientService;
        this.medecinService = medecinService;
        this.rendezVousService = rendezVousService;
    }
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("totalPatients", patientService.countPatients());
        model.addAttribute("totalMedecins", medecinService.countMedecins());
        model.addAttribute("totalRendezVous", rendezVousService.countRendezVous());
        model.addAttribute("rdvPlanifies", rendezVousService.countByStatut(StatutRendezVous.PLANIFIE));
        model.addAttribute("prochains", rendezVousService.getUpcomingRendezVous().stream().limit(5).toList());
        return "index";
    }
}
