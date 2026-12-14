package com.example.gestionecole.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "filieres")
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le code est obligatoire")
    @Pattern(regexp = "^[A-Z0-9]{2,10}$", message = "2 à 10 lettres MAJUSCULES ou chiffres (ex : INFO)")
    @Column(nullable = false, unique = true, length = 10)
    private String code;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "100 caractères maximum")
    @Column(nullable = false, length = 100)
    private String nom;

    @Size(max = 255, message = "255 caractères maximum")
    private String description;

    public Filiere() {
    }

    public Filiere(String code, String nom, String description) {
        this.code = code;
        this.nom = nom;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
