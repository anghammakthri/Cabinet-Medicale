package com.isitcom.cabinetmedical.entities;

public enum StatutRendezVous {
    PLANIFIE("Planifié"),
    CONFIRME("Confirmé"),
    TERMINE("Terminé"),
    ANNULE("Annulé");

    private final String libelle;

    StatutRendezVous(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
