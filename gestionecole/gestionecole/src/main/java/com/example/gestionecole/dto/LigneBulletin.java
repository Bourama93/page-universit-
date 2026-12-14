package com.example.gestionecole.dto;

import com.example.gestionecole.model.Matiere;

import java.math.BigDecimal;

/** Une ligne du bulletin : une matière et ses notes. */
public class LigneBulletin {

    private final Matiere matiere;
    private final BigDecimal noteDevoir;   // null si pas encore saisie
    private final BigDecimal noteExamen;   // null si pas encore saisie
    private final BigDecimal moyenne;      // null si aucune note

    public LigneBulletin(Matiere matiere, BigDecimal noteDevoir, BigDecimal noteExamen, BigDecimal moyenne) {
        this.matiere = matiere;
        this.noteDevoir = noteDevoir;
        this.noteExamen = noteExamen;
        this.moyenne = moyenne;
    }

    /** Points = moyenne x coefficient (null si pas de moyenne). */
    public BigDecimal getPoints() {
        if (moyenne == null) {
            return null;
        }
        return moyenne.multiply(BigDecimal.valueOf(matiere.getCoefficient()));
    }

    public Matiere getMatiere() { return matiere; }
    public BigDecimal getNoteDevoir() { return noteDevoir; }
    public BigDecimal getNoteExamen() { return noteExamen; }
    public BigDecimal getMoyenne() { return moyenne; }
}
