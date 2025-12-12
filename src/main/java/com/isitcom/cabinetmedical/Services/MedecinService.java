package com.isitcom.cabinetmedical.Services;
import com.isitcom.cabinetmedical.Repositories.MedecinRepository;
import com.isitcom.cabinetmedical.entities.Medecin;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedecinService implements IMedecinService{

    private final MedecinRepository medecinRepository;

    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    @Override
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAllByOrderByNomAsc();
    }

    @Override
    public Optional<Medecin> getMedecinById(Long id) {
        return medecinRepository.findById(id);
    }

    @Override
    public Medecin saveMedecin(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    @Override
    public void deleteMedecin(Long id) {
        medecinRepository.deleteById(id);
    }

    @Override
    public List<Medecin> searchBySpecialite(String specialite) {
        if (specialite == null || specialite.trim().isEmpty()) {
            return getAllMedecins();
        }
        return medecinRepository.findBySpecialiteContainingIgnoreCase(specialite);
    }

    @Override
    public long countMedecins() {
        return medecinRepository.count();
    }
}
