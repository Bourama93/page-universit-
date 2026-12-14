package com.example.gestionecole.controller;

import com.example.gestionecole.dto.InscriptionForm;
import com.example.gestionecole.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UtilisateurService utilisateurService;

    public AuthController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("/connexion")
    public String connexion() {
        return "auth/connexion";
    }

    @GetMapping("/inscription")
    public String inscriptionFormulaire(Model model) {
        model.addAttribute("form", new InscriptionForm());
        return "auth/inscription";
    }

    @PostMapping("/inscription")
    public String inscrire(@Valid @ModelAttribute("form") InscriptionForm form,
                           BindingResult result,
                           RedirectAttributes redirect) {
        if (form.getMotDePasse() != null && !form.getMotDePasse().equals(form.getConfirmation())) {
            result.rejectValue("confirmation", "mdp.different", "Les mots de passe ne correspondent pas");
        }
        if (utilisateurService.emailExiste(form.getEmail())) {
            result.rejectValue("email", "email.existe", "Un compte existe déjà avec cet email");
        }
        if (result.hasErrors()) {
            return "auth/inscription";
        }
        utilisateurService.inscrire(form);
        redirect.addFlashAttribute("succes",
                "Compte créé ! Un administrateur doit l'activer avant votre première connexion.");
        return "redirect:/connexion";
    }

    @GetMapping("/acces-refuse")
    public String accesRefuse() {
        return "acces-refuse";
    }
}
