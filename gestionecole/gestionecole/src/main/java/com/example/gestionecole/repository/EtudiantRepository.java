package com.example.gestionecole.repository;

import com.example.gestionecole.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByMatriculeIgnoreCase(String matricule);

    boolean existsByFiliereId(Long filiereId);

    long countByFiliereId(Long filiereId);

    // Recherche dans toutes les filières
    @Query("""
           SELECT e FROM Etudiant e
           WHERE LOWER(e.nom) LIKE :motif
              OR LOWER(e.prenom) LIKE :motif
              OR LOWER(e.matricule) LIKE :motif
           ORDER BY e.nom, e.prenom
           """)
    List<Etudiant> rechercher(@Param("motif") String motif);

    // Recherche limitée à une filière
    @Query("""
           SELECT e FROM Etudiant e
           WHERE e.filiere.id = :filiereId
             AND (LOWER(e.nom) LIKE :motif
               OR LOWER(e.prenom) LIKE :motif
               OR LOWER(e.matricule) LIKE :motif)
           ORDER BY e.nom, e.prenom
           """)
    List<Etudiant> rechercherDansFiliere(@Param("filiereId") Long filiereId, @Param("motif") String motif);
}
