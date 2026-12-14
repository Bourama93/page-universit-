package com.example.gestionecole.repository;

import com.example.gestionecole.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    // Comptes en attente d'abord (actif = false), puis par nom
    List<Utilisateur> findAllByOrderByActifAscNomAscPrenomAsc();

    long countByActifFalse();
}
