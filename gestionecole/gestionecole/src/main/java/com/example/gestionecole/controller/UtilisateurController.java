package com.example.gestionecole.controller;

import com.example.gestionecole.service.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.listerTout());
        return "utilisateurs/liste";
    }

    @PostMapping("/{id}/role")
    public String changerRole(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        try {
            utilisateurService.changerRole(id, principal.getName());
            redirect.addFlashAttribute("succes", "Rôle modifié (effectif à la prochaine connexion de l'utilisateur).");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("erreur", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }

    @PostMapping("/{id}/actif")
    public String basculerActif(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        try {
            utilisateurService.basculerActif(id, principal.getName());
            redirect.addFlashAttribute("succes", "Statut du compte modifié.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("erreur", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }
}
