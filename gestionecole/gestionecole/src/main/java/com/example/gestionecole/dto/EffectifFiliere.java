package com.example.gestionecole.dto;

import com.example.gestionecole.model.Filiere;

/** Une filière et son nombre d'étudiants (tableau de bord). */
public class EffectifFiliere {

    private final Filiere filiere;
    private final long effectif;

    public EffectifFiliere(Filiere filiere, long effectif) {
        this.filiere = filiere;
        this.effectif = effectif;
    }

    public Filiere getFiliere() { return filiere; }
    public long getEffectif() { return effectif; }
}
