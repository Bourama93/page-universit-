package com.example.gestionecole.dto;

import com.example.gestionecole.model.TypeEvaluation;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class NoteForm {

    @NotNull
    private Long etudiantId;

    @NotNull(message = "Choisissez une matière")
    private Long matiereId;

    @NotNull(message = "Choisissez le type d'évaluation")
    private TypeEvaluation type;

    @NotNull(message = "La note est obligatoire")
    @DecimalMin(value = "0", message = "La note ne peut pas être négative")
    @DecimalMax(value = "20", message = "La note ne peut pas dépasser 20")
    @Digits(integer = 2, fraction = 2, message = "2 décimales maximum")
    private BigDecimal valeur;

    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }

    public Long getMatiereId() { return matiereId; }
    public void setMatiereId(Long matiereId) { this.matiereId = matiereId; }

    public TypeEvaluation getType() { return type; }
    public void setType(TypeEvaluation type) { this.type = type; }

    public BigDecimal getValeur() { return valeur; }
    public void setValeur(BigDecimal valeur) { this.valeur = valeur; }
}
