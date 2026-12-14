package com.example.gestionecole.service;

import com.example.gestionecole.dto.InscriptionForm;
import com.example.gestionecole.model.Role;
import com.example.gestionecole.model.Utilisateur;
import com.example.gestionecole.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean emailExiste(String email) {
        return email != null && utilisateurRepository.existsByEmailIgnoreCase(email.trim());
    }

    /** Crée un compte ENSEIGNANT inactif : un ADMIN devra l'activer. */
    public Utilisateur inscrire(InscriptionForm form) {
        Utilisateur u = new Utilisateur();
        u.setNom(form.getNom().trim());
        u.setPrenom(form.getPrenom().trim());
        u.setEmail(form.getEmail().trim().toLowerCase());
        u.setMotDePasse(passwordEncoder.encode(form.getMotDePasse()));
        u.setRole(Role.ENSEIGNANT);
        u.setActif(false);
        return utilisateurRepository.save(u);
    }

    public List<Utilisateur> listerTout() {
        return utilisateurRepository.findAllByOrderByActifAscNomAscPrenomAsc();
    }

    public long compterEnAttente() {
        return utilisateurRepository.countByActifFalse();
    }

    public Utilisateur trouverParId(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable (id = " + id + ")"));
    }

    @Transactional
    public void changerRole(Long id, String emailConnecte) {
        Utilisateur u = trouverParId(id);
        verifierPasSoiMeme(u, emailConnecte);
        u.setRole(u.getRole() == Role.ADMIN ? Role.ENSEIGNANT : Role.ADMIN);
    }

    @Transactional
    public void basculerActif(Long id, String emailConnecte) {
        Utilisateur u = trouverParId(id);
        verifierPasSoiMeme(u, emailConnecte);
        u.setActif(!u.isActif());
    }

    private void verifierPasSoiMeme(Utilisateur u, String emailConnecte) {
        if (u.getEmail().equalsIgnoreCase(emailConnecte)) {
            throw new IllegalStateException("Vous ne pouvez pas modifier votre propre compte.");
        }
    }
}
