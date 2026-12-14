package com.example.gestionecole.controller;

import com.example.gestionecole.model.Utilisateur;
import com.example.gestionecole.repository.UtilisateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UtilisateurRepository utilisateurRepository;

    public GlobalControllerAdvice(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return null;
        }
        return utilisateurRepository.findByEmailIgnoreCase(auth.getName()).orElse(null);
    }

    @ModelAttribute("estAdmin")
    public boolean estAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    /** Nombre de comptes à valider (pastille dans la sidebar, ADMIN uniquement). */
    @ModelAttribute("nbComptesEnAttente")
    public long nbComptesEnAttente() {
        return estAdmin() ? utilisateurRepository.countByActifFalse() : 0;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String introuvable(IllegalArgumentException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "erreur";
    }
}
