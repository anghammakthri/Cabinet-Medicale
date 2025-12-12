package com.isitcom.cabinetmedical.Services;

import com.isitcom.cabinetmedical.entities.RendezVous;
import com.isitcom.cabinetmedical.entities.StatutRendezVous;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IRendezVousService {
    List<RendezVous> getAllRendezVous();
    Optional<RendezVous> getRendezVousById(Long id);
    RendezVous saveRendezVous(RendezVous rendezVous);
    void deleteRendezVous(Long id);
    List<RendezVous> getRendezVousByPatient(Long patientId);
    List<RendezVous> getRendezVousByMedecin(Long medecinId);
    List<RendezVous> getUpcomingRendezVous();
    List<RendezVous> getRendezVousByDateRange(LocalDateTime debut, LocalDateTime fin);
    void updateStatut(Long id, StatutRendezVous statut);



}


