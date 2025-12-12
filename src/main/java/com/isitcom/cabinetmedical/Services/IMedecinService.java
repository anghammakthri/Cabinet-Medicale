package com.isitcom.cabinetmedical.Services;

import com.isitcom.cabinetmedical.entities.Medecin;

import java.util.List;
import java.util.Optional;

public interface IMedecinService {
    List<Medecin> getAllMedecins();
    Optional<Medecin> getMedecinById(Long id);
    Medecin saveMedecin(Medecin medecin);
    void deleteMedecin(Long id);
    List<Medecin> searchBySpecialite(String specialite);
    long countMedecins();
}
