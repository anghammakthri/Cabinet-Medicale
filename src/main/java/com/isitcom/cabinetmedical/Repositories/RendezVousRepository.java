package com.isitcom.cabinetmedical.Repositories;

import com.isitcom.cabinetmedical.entities.RendezVous;
import com.isitcom.cabinetmedical.entities.StatutRendezVous;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RendezVousRepository extends JpaRepository<RendezVous , Long> {
    List<RendezVous> findByPatientId(Long patientId);
    List<RendezVous> findByMedecinId(Long medecinId);
    List<RendezVous> findByStatut(StatutRendezVous statut);
    @Query("SELECT r FROM RendezVous r WHERE r.dateHeure BETWEEN :debut AND :fin ORDER BY r.dateHeure ASC")
    List<RendezVous> findByDateHeureBetween(@Param("debut") LocalDateTime debut, @Param("fin") LocalDateTime fin);
    @Query("SELECT r FROM RendezVous r WHERE r.dateHeure >= :now ORDER BY r.dateHeure ASC")
    List<RendezVous> findUpcomingRendezVous(@Param("now") LocalDateTime now);
    long countByStatut(StatutRendezVous statut);
}
