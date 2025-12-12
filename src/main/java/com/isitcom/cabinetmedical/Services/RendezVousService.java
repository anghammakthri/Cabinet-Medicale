package com.isitcom.cabinetmedical.Services;

import com.isitcom.cabinetmedical.Repositories.RendezVousRepository;
import com.isitcom.cabinetmedical.entities.RendezVous;
import com.isitcom.cabinetmedical.entities.StatutRendezVous;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RendezVousService implements IRendezVousService{
    private final RendezVousRepository rendezVousRepository;

    public RendezVousService(RendezVousRepository rendezVousRepository) {
        this.rendezVousRepository = rendezVousRepository;
    }

    @Override
    public List<RendezVous> getAllRendezVous() {
        return rendezVousRepository.findAll();
    }

    @Override
    public Optional<RendezVous> getRendezVousById(Long id) {
        return rendezVousRepository.findById(id);
    }

    @Override
    public RendezVous saveRendezVous(RendezVous rendezVous) {
        return rendezVousRepository.save(rendezVous);
    }

    @Override
    public void deleteRendezVous(Long id) {
        rendezVousRepository.deleteById(id);
    }

    @Override
    public List<RendezVous> getRendezVousByPatient(Long patientId) {
        return rendezVousRepository.findByPatientId(patientId);
    }

    @Override
    public List<RendezVous> getRendezVousByMedecin(Long medecinId) {
        return rendezVousRepository.findByMedecinId(medecinId);
    }

    @Override
    public List<RendezVous> getUpcomingRendezVous() {
        return rendezVousRepository.findUpcomingRendezVous(LocalDateTime.now());
    }

    @Override
    public List<RendezVous> getRendezVousByDateRange(LocalDateTime debut, LocalDateTime fin) {
        return null;
    }

    @Override
    public void updateStatut(Long id, StatutRendezVous statut) {
        rendezVousRepository.findById(id).ifPresent(rdv -> {
            rdv.setStatut(statut);
            rendezVousRepository.save(rdv);
        });
    }
    public long countByStatut(StatutRendezVous statut) {
        return rendezVousRepository.countByStatut(statut);
    }

    public long countRendezVous() {
        return rendezVousRepository.count();
    }
}
