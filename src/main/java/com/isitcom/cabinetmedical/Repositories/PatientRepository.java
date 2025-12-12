package com.isitcom.cabinetmedical.Repositories;

import com.isitcom.cabinetmedical.entities.Patient;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
    List<Patient> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
    @Query("SELECT p FROM Patient p ORDER BY p.nom ASC")
    List<Patient> findAllOrderByNom();
}
