package com.example.gestionecole.model;

public enum TypeEvaluation {

    DEVOIR("Devoir"),
    EXAMEN("Examen");

    private final String libelle;

    TypeEvaluation(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
