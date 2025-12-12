package com.isitcom.cabinetmedical.Services;

import com.isitcom.cabinetmedical.entities.Patient;

import java.util.List;
import java.util.Optional;

public interface IPatientService {
    List<Patient> getAllPatients();
    Optional<Patient> getPatientById(Long id);
    Patient savePatient(Patient patient);
    void deletePatient(Long id);
    List<Patient> searchPatients(String keyword);
    long countPatients();
}
