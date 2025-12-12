package com.isitcom.cabinetmedical.entities;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medecins")
@Data
public class Medecin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
    @Column(nullable = false)
    private String nom;
    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
    @Column(nullable = false)
    private String prenom;
    @NotBlank(message = "Le sexe est obligatoire")
    @Column(nullable = false)
    private String sexe;

    @NotBlank(message = "La spécialité est obligatoire")
    @Column(nullable = false)
    private String specialite;

    @NotBlank(message = "Le téléphone est obligatoire")
    @Pattern(regexp = "^[0-9]{8,15}$", message = "Le numéro de téléphone doit contenir entre 8 et 15 chiffres")
    @Column(nullable = false)
    private String telephone;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "numero_ordre", length = 20)
    private String numeroOrdre;

    @Column(length = 200)
    private String adresseCabinet;

    @Column(length = 500)
    private String diplomes;

    @Column(name = "annees_experience")
    private Integer anneesExperience;

    @Column(name = "tarif_consultation")
    private Double tarifConsultation;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(length = 1000)
    private String bio;

    @OneToMany(mappedBy = "medecin", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<RendezVous> rendezVous = new ArrayList<>();

    public String getNomComplet() {
        return "Dr. " + prenom + " " + nom;
    }

    public String getPhotoUrlOrDefault() {
        if (photoUrl != null && !photoUrl.isEmpty()) {
            return photoUrl;
        }
        return sexe != null && sexe.equals("F") ? "/images/docteur-femme.png" : "/images/docteur-homme.png";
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

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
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

    public String getNumeroOrdre() {
        return numeroOrdre;
    }

    public void setNumeroOrdre(String numeroOrdre) {
        this.numeroOrdre = numeroOrdre;
    }

    public String getAdresseCabinet() {
        return adresseCabinet;
    }

    public void setAdresseCabinet(String adresseCabinet) {
        this.adresseCabinet = adresseCabinet;
    }

    public String getDiplomes() {
        return diplomes;
    }

    public void setDiplomes(String diplomes) {
        this.diplomes = diplomes;
    }

    public Integer getAnneesExperience() {
        return anneesExperience;
    }

    public void setAnneesExperience(Integer anneesExperience) {
        this.anneesExperience = anneesExperience;
    }

    public Double getTarifConsultation() {
        return tarifConsultation;
    }

    public void setTarifConsultation(Double tarifConsultation) {
        this.tarifConsultation = tarifConsultation;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<RendezVous> getRendezVous() {
        return rendezVous;
    }

    public void setRendezVous(List<RendezVous> rendezVous) {
        this.rendezVous = rendezVous;
    }

    public Medecin(Long id, String nom, String prenom, String sexe, String specialite, String telephone, String email, String numeroOrdre, String adresseCabinet, String diplomes, Integer anneesExperience, Double tarifConsultation, String photoUrl, String bio, List<RendezVous> rendezVous) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.specialite = specialite;
        this.telephone = telephone;
        this.email = email;
        this.numeroOrdre = numeroOrdre;
        this.adresseCabinet = adresseCabinet;
        this.diplomes = diplomes;
        this.anneesExperience = anneesExperience;
        this.tarifConsultation = tarifConsultation;
        this.photoUrl = photoUrl;
        this.bio = bio;
        this.rendezVous = rendezVous;
    }

    public Medecin() {
    }
}
