package com.isitcom.cabinetmedical.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="patients")
@Data

public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "le nom est obligatoire")
    @Size(min=2 , max = 50 , message = "Le nom doit contenir entre 2 et 50 caractères")
    @Column(nullable = false)
    private String nom;
    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min=2 , max=50 , message = "Le prénom doit contenir entre 2 et 50 caractères")
    @Column(nullable = false)
    private String prenom;
    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    @Column(nullable = false)
    private LocalDate dateNaissance;
    @NotBlank(message = "Le sexe est obligatoire")
    @Column(nullable = false)
    private String sexe;
    @NotBlank(message = "Le téléphone est obligatoire")
    @Pattern(regexp = "^[0-9]{8,15}$", message = "Le numéro de téléphone doit contenir entre 8 et 15 chiffres")
    @Column(nullable = false)
    private String telephone;
    @Email(message = "L'email doit être valide")
    private String email;
    @NotBlank(message = "L'adresse est obligatoire")
    @Column(length = 200)
    private String adresse;
    @Column(length = 500)
    private String antecedents;
    @Column(length = 100)
    private String ville;
    @Column(length = 10)
    private String codePostal;
    @Column(length = 500)
    private String allergies;
    @Column(name = "groupe_sanguin", length = 5)
    private String groupeSanguin;

    @Column(name = "numero_securite_sociale", length = 15)
    private String numeroSecuriteSociale;

    @Column(name = "photo_url")
    private String photoUrl;
    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL,orphanRemoval = true)
    @ToString.Exclude
    private List<RendezVous> rendezVous=new ArrayList<>();
    public String getNomComplet(){
        return prenom+" "+nom;
    }
    public int getAge(){
        return LocalDate.now().getYear() - dateNaissance.getYear();
    }
    public String getPhotoUrlOrDefault() {
        if (photoUrl != null && !photoUrl.isEmpty()) {
            return photoUrl;
        }
        return sexe != null && sexe.equals("F") ? "/images/avatar-femme.png" : "/images/avatar-homme.png";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getAntecedents() {
        return antecedents;
    }

    public void setAntecedents(String antecedents) {
        this.antecedents = antecedents;
    }

    public List<RendezVous> getRendezVous() {
        return rendezVous;
    }

    public void setRendezVous(List<RendezVous> rendezVous) {
        this.rendezVous = rendezVous;
    }

    public Patient(Long id, String nom, String prenom, @NotNull(message = "La date de naissance est obligatoire") LocalDate dateNaissance, String sexe, String telephone, String email, String adresse, String antecedents, String ville, String codePostal, String allergies, String groupeSanguin, String numeroSecuriteSociale, String photoUrl, List<RendezVous> rendezVous) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
        this.antecedents = antecedents;
        this.ville = ville;
        this.codePostal = codePostal;
        this.allergies = allergies;
        this.groupeSanguin = groupeSanguin;
        this.numeroSecuriteSociale = numeroSecuriteSociale;
        this.photoUrl = photoUrl;
        this.rendezVous = rendezVous;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public String getNumeroSecuriteSociale() {
        return numeroSecuriteSociale;
    }

    public void setNumeroSecuriteSociale(String numeroSecuriteSociale) {
        this.numeroSecuriteSociale = numeroSecuriteSociale;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public Patient() {
    }
}
