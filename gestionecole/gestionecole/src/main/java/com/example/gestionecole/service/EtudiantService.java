package com.example.gestionecole.service;

import com.example.gestionecole.model.Etudiant;
import com.example.gestionecole.repository.EtudiantRepository;
import com.example.gestionecole.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final NoteRepository noteRepository;

    public EtudiantService(EtudiantRepository etudiantRepository, NoteRepository noteRepository) {
        this.etudiantRepository = etudiantRepository;
        this.noteRepository = noteRepository;
    }

    public List<Etudiant> rechercher(String motCle, Long filiereId) {
        String motif = "%" + (motCle == null ? "" : motCle.trim().toLowerCase()) + "%";
        if (filiereId == null) {
            return etudiantRepository.rechercher(motif);
        }
        return etudiantRepository.rechercherDansFiliere(filiereId, motif);
    }

    public Etudiant trouverParId(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable (id = " + id + ")"));
    }

    public Etudiant enregistrer(Etudiant etudiant) {
        etudiant.setMatricule(etudiant.getMatricule().trim().toUpperCase());
        return etudiantRepository.save(etudiant);
    }

    public boolean matriculeDejaUtilise(Etudiant etudiant) {
        if (etudiant.getMatricule() == null || etudiant.getMatricule().isBlank()) {
            return false;
        }
        return etudiantRepository.findByMatriculeIgnoreCase(etudiant.getMatricule().trim())
                .map(existant -> !existant.getId().equals(etudiant.getId()))
                .orElse(false);
    }

    /** Supprime l'étudiant ET ses notes, dans une seule transaction. */
    @Transactional
    public void supprimer(Long id) {
        noteRepository.deleteByEtudiantId(id);
        etudiantRepository.deleteById(id);
    }

    public long compter() {
        return etudiantRepository.count();
    }
}
