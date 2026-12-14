package com.example.gestionecole.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "matieres")
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "100 caractères maximum")
    @Column(nullable = false, length = 100)
    private String nom;

    @NotNull(message = "Le coefficient est obligatoire")
    @Min(value = 1, message = "Coefficient minimum : 1")
    @Max(value = 10, message = "Coefficient maximum : 10")
    @Column(nullable = false)
    private Integer coefficient;

    @NotNull(message = "Choisissez une filière")
    @ManyToOne
    @JoinColumn(name = "filiere_id", nullable = false)
    private Filiere filiere;

    public Matiere() {
    }

    public Matiere(String nom, Integer coefficient, Filiere filiere) {
        this.nom = nom;
        this.coefficient = coefficient;
        this.filiere = filiere;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Integer getCoefficient() { return coefficient; }
    public void setCoefficient(Integer coefficient) { this.coefficient = coefficient; }

    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }
}
