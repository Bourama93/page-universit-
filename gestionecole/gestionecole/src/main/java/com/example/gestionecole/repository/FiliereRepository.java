package com.example.gestionecole.repository;

import com.example.gestionecole.model.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {

    Optional<Filiere> findByCodeIgnoreCase(String code);
}
