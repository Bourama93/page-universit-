package com.example.gestionecole.repository;

import com.example.gestionecole.model.Note;
import com.example.gestionecole.model.TypeEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByEtudiantId(Long etudiantId);

    Optional<Note> findByEtudiantIdAndMatiereIdAndType(Long etudiantId, Long matiereId, TypeEvaluation type);

    List<Note> findAllByOrderByDateSaisieDesc();

    // Navigation dans deux relations : note.etudiant.filiere.id
    List<Note> findByEtudiantFiliereIdOrderByDateSaisieDesc(Long filiereId);

    List<Note> findTop5ByOrderByDateSaisieDesc();

    boolean existsByMatiereId(Long matiereId);

    // Suppression générée par Spring Data (doit être appelée dans une transaction)
    void deleteByEtudiantId(Long etudiantId);
}
