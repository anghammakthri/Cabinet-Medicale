package com.isitcom.cabinetmedical.Repositories;

import com.isitcom.cabinetmedical.entities.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedecinRepository extends JpaRepository<Medecin , Long> {
    List<Medecin> findBySpecialiteContainingIgnoreCase(String specialite);
    boolean existsByEmail(String email);
    List<Medecin> findAllByOrderByNomAsc();

}
