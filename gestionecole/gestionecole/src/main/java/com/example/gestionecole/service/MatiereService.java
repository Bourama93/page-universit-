package com.example.gestionecole.service;

import com.example.gestionecole.model.Matiere;
import com.example.gestionecole.repository.MatiereRepository;
import com.example.gestionecole.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatiereService {

    private final MatiereRepository matiereRepository;
    private final NoteRepository noteRepository;

    public MatiereService(MatiereRepository matiereRepository, NoteRepository noteRepository) {
        this.matiereRepository = matiereRepository;
        this.noteRepository = noteRepository;
    }

    public List<Matiere> listerTout() {
        return matiereRepository.findAllByOrderByFiliereNomAscNomAsc();
    }

    public List<Matiere> parFiliere(Long filiereId) {
        return matiereRepository.findByFiliereIdOrderByNomAsc(filiereId);
    }

    public Matiere trouverParId(Long id) {
        return matiereRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Matière introuvable (id = " + id + ")"));
    }

    public Matiere enregistrer(Matiere matiere) {
        return matiereRepository.save(matiere);
    }

    public void supprimer(Long id) {
        if (noteRepository.existsByMatiereId(id)) {
            throw new IllegalStateException("Impossible : des notes existent pour cette matière.");
        }
        matiereRepository.deleteById(id);
    }

    public long compter() {
        return matiereRepository.count();
    }
}
