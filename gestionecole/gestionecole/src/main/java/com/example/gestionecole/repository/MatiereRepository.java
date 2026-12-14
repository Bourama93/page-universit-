package com.example.gestionecole.repository;

import com.example.gestionecole.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatiereRepository extends JpaRepository<Matiere, Long> {

    List<Matiere> findByFiliereIdOrderByNomAsc(Long filiereId);

    // Tri sur un attribut de la relation : filiere.nom, puis nom
    List<Matiere> findAllByOrderByFiliereNomAscNomAsc();

    boolean existsByFiliereId(Long filiereId);
}
