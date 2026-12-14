package com.example.gestionecole.service;

import com.example.gestionecole.dto.Bulletin;
import com.example.gestionecole.dto.LigneBulletin;
import com.example.gestionecole.dto.NoteForm;
import com.example.gestionecole.model.*;
import com.example.gestionecole.repository.EtudiantRepository;
import com.example.gestionecole.repository.MatiereRepository;
import com.example.gestionecole.repository.NoteRepository;
import com.example.gestionecole.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    public static final BigDecimal POIDS_DEVOIR = new BigDecimal("0.4");
    public static final BigDecimal POIDS_EXAMEN = new BigDecimal("0.6");

    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;
    private final MatiereRepository matiereRepository;
    private final UtilisateurRepository utilisateurRepository;

    public NoteService(NoteRepository noteRepository, EtudiantRepository etudiantRepository,
                       MatiereRepository matiereRepository, UtilisateurRepository utilisateurRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
        this.matiereRepository = matiereRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    // =================== SAISIE ===================

    /**
     * Enregistre une note. S'il existe déjà une note du même type pour cette matière,
     * elle est remplacée. Renvoie true si c'est une nouvelle note, false si c'est une correction.
     */
    @Transactional
    public boolean enregistrer(NoteForm form, String emailSaisisseur) {
        Etudiant etudiant = etudiantRepository.findById(form.getEtudiantId())
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable"));
        Matiere matiere = matiereRepository.findById(form.getMatiereId())
                .orElseThrow(() -> new IllegalArgumentException("Matière introuvable"));
        Utilisateur saisisseur = utilisateurRepository.findByEmailIgnoreCase(emailSaisisseur)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));

        // Règle métier : la matière doit appartenir à la filière de l'étudiant
        if (!matiere.getFiliere().getId().equals(etudiant.getFiliere().getId())) {
            throw new IllegalStateException("« " + matiere.getNom()
                    + " » n'est pas une matière de la filière de cet étudiant.");
        }

        Note note = noteRepository
                .findByEtudiantIdAndMatiereIdAndType(etudiant.getId(), matiere.getId(), form.getType())
                .orElseGet(Note::new);               // existante, ou nouvelle si absente
        boolean nouvelle = (note.getId() == null);

        note.setEtudiant(etudiant);
        note.setMatiere(matiere);
        note.setType(form.getType());
        note.setValeur(form.getValeur().setScale(2, RoundingMode.HALF_UP));
        note.setDateSaisie(LocalDateTime.now());
        note.setSaisiePar(saisisseur);
        noteRepository.save(note);
        return nouvelle;
    }

    public Optional<Note> trouver(Long etudiantId, Long matiereId, TypeEvaluation type) {
        return noteRepository.findByEtudiantIdAndMatiereIdAndType(etudiantId, matiereId, type);
    }

    public List<Note> lister(Long filiereId) {
        if (filiereId == null) {
            return noteRepository.findAllByOrderByDateSaisieDesc();
        }
        return noteRepository.findByEtudiantFiliereIdOrderByDateSaisieDesc(filiereId);
    }

    public List<Note> dernieres() {
        return noteRepository.findTop5ByOrderByDateSaisieDesc();
    }

    public long compter() {
        return noteRepository.count();
    }

    public void supprimer(Long id) {
        noteRepository.deleteById(id);
    }

    // =================== BULLETIN ===================

    public Bulletin bulletin(Etudiant etudiant) {
        List<Matiere> matieres = matiereRepository.findByFiliereIdOrderByNomAsc(etudiant.getFiliere().getId());
        List<Note> notes = noteRepository.findByEtudiantId(etudiant.getId());

        List<LigneBulletin> lignes = new ArrayList<>();
        BigDecimal totalPoints = BigDecimal.ZERO;
        int totalCoefficients = 0;

        for (Matiere matiere : matieres) {
            BigDecimal devoir = chercherNote(notes, matiere, TypeEvaluation.DEVOIR);
            BigDecimal examen = chercherNote(notes, matiere, TypeEvaluation.EXAMEN);
            BigDecimal moyenne = moyenneMatiere(devoir, examen);

            LigneBulletin ligne = new LigneBulletin(matiere, devoir, examen, moyenne);
            lignes.add(ligne);

            // Seules les matières notées comptent dans la moyenne générale
            if (moyenne != null) {
                totalPoints = totalPoints.add(ligne.getPoints());
                totalCoefficients += matiere.getCoefficient();
            }
        }

        BigDecimal moyenneGenerale = null;
        if (totalCoefficients > 0) {
            moyenneGenerale = totalPoints.divide(BigDecimal.valueOf(totalCoefficients), 2, RoundingMode.HALF_UP);
        }
        return new Bulletin(etudiant, lignes, moyenneGenerale, totalCoefficients);
    }

    /** Valeur de la note de ce type dans cette matière, ou null si absente. */
    private BigDecimal chercherNote(List<Note> notes, Matiere matiere, TypeEvaluation type) {
        return notes.stream()
                .filter(n -> n.getMatiere().getId().equals(matiere.getId()) && n.getType() == type)
                .map(Note::getValeur)
                .findFirst()
                .orElse(null);
    }

    /** 40 % devoir + 60 % examen ; si une seule note existe, c'est elle. */
    private BigDecimal moyenneMatiere(BigDecimal devoir, BigDecimal examen) {
        if (devoir == null && examen == null) return null;
        if (devoir == null) return examen;
        if (examen == null) return devoir;
        return devoir.multiply(POIDS_DEVOIR)
                .add(examen.multiply(POIDS_EXAMEN))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
