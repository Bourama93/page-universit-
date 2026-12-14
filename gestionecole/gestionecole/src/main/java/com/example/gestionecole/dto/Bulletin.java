package com.example.gestionecole.dto;

import com.example.gestionecole.model.Etudiant;

import java.math.BigDecimal;
import java.util.List;

public class Bulletin {

    private final Etudiant etudiant;
    private final List<LigneBulletin> lignes;
    private final BigDecimal moyenneGenerale;   // null si aucune note
    private final int totalCoefficients;

    public Bulletin(Etudiant etudiant, List<LigneBulletin> lignes,
                    BigDecimal moyenneGenerale, int totalCoefficients) {
        this.etudiant = etudiant;
        this.lignes = lignes;
        this.moyenneGenerale = moyenneGenerale;
        this.totalCoefficients = totalCoefficients;
    }

    public boolean isAdmis() {
        return moyenneGenerale != null && moyenneGenerale.compareTo(BigDecimal.TEN) >= 0;
    }

    public String getMention() {
        if (moyenneGenerale == null) return "—";
        if (moyenneGenerale.compareTo(new BigDecimal("16")) >= 0) return "Très bien";
        if (moyenneGenerale.compareTo(new BigDecimal("14")) >= 0) return "Bien";
        if (moyenneGenerale.compareTo(new BigDecimal("12")) >= 0) return "Assez bien";
        if (moyenneGenerale.compareTo(BigDecimal.TEN) >= 0) return "Passable";
        return "Insuffisant";
    }

    public Etudiant getEtudiant() { return etudiant; }
    public List<LigneBulletin> getLignes() { return lignes; }
    public BigDecimal getMoyenneGenerale() { return moyenneGenerale; }
    public int getTotalCoefficients() { return totalCoefficients; }
}
