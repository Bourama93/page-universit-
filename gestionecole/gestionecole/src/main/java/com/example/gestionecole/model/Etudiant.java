package com.example.gestionecole.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le matricule est obligatoire")
    @Pattern(regexp = "^[A-Z0-9-]{3,20}$", message = "MAJUSCULES, chiffres et tirets (ex : INFO-2026-001)")
    @Column(nullable = false, unique = true, length = 20)
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date doit être dans le passé")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)   // format "2005-03-21" (champ <input type="date">)
    private LocalDate dateNaissance;

    @Email(message = "Format d'email invalide")
    @Size(max = 120)
    @Column(length = 120)
    private String email;

    @Pattern(regexp = "^$|^[0-9 +]{8,20}$", message = "Numéro invalide")
    @Column(length = 20)
    private String telephone;

    @NotNull(message = "Choisissez une filière")
    @ManyToOne
    @JoinColumn(name = "filiere_id", nullable = false)
    private Filiere filiere;

    public Etudiant() {
    }

    public Etudiant(String matricule, String nom, String prenom, LocalDate dateNaissance, Filiere filiere) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.filiere = filiere;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }
}
