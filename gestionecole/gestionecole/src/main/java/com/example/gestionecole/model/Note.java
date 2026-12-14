package com.example.gestionecole.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "notes",
       uniqueConstraints = @UniqueConstraint(
               name = "uk_note_etudiant_matiere_type",
               columnNames = {"etudiant_id", "matiere_id", "type"}))
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "matiere_id")
    private Matiere matiere;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TypeEvaluation type;

    // Note sur 20 : 2 chiffres avant la virgule, 2 après (ex : 14.25)
    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal valeur;

    @Column(nullable = false)
    private LocalDateTime dateSaisie;

    @ManyToOne(optional = false)
    @JoinColumn(name = "saisie_par_id")
    private Utilisateur saisiePar;

    public Note() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Matiere getMatiere() { return matiere; }
    public void setMatiere(Matiere matiere) { this.matiere = matiere; }

    public TypeEvaluation getType() { return type; }
    public void setType(TypeEvaluation type) { this.type = type; }

    public BigDecimal getValeur() { return valeur; }
    public void setValeur(BigDecimal valeur) { this.valeur = valeur; }

    public LocalDateTime getDateSaisie() { return dateSaisie; }
    public void setDateSaisie(LocalDateTime dateSaisie) { this.dateSaisie = dateSaisie; }

    public Utilisateur getSaisiePar() { return saisiePar; }
    public void setSaisiePar(Utilisateur saisiePar) { this.saisiePar = saisiePar; }
}
