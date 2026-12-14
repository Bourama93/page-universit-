package com.example.gestionecole.service;

import com.example.gestionecole.model.Utilisateur;
import com.example.gestionecole.repository.UtilisateurRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurDetailsService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Utilisateur u = utilisateurRepository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new UsernameNotFoundException("Aucun compte pour " + email));

        return User.withUsername(u.getEmail())
                .password(u.getMotDePasse())      // hash BCrypt
                .roles(u.getRole().name())        // devient ROLE_ADMIN ou ROLE_ENSEIGNANT
                .disabled(!u.isActif())           // compte en attente => connexion refusée
                .build();
    }
}
