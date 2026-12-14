package com.example.gestionecole.controller;

import com.example.gestionecole.model.Filiere;
import com.example.gestionecole.service.FiliereService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("effectifs", filiereService.effectifs());
        return "filieres/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/formulaire";
    }

    @GetMapping("/{id}/modifier")
    public String formulaireModification(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.trouverParId(id));
        return "filieres/formulaire";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@Valid @ModelAttribute("filiere") Filiere filiere,
                              BindingResult result,
                              RedirectAttributes redirect) {
        if (filiereService.codeDejaUtilise(filiere)) {
            result.rejectValue("code", "code.existe", "Ce code est déjà utilisé");
        }
        if (result.hasErrors()) {
            return "filieres/formulaire";
        }
        filiereService.enregistrer(filiere);
        redirect.addFlashAttribute("succes", "Filière « " + filiere.getNom() + " » enregistrée.");
        return "redirect:/filieres";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            filiereService.supprimer(id);
            redirect.addFlashAttribute("succes", "Filière supprimée.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("erreur", e.getMessage());
        }
        return "redirect:/filieres";
    }
}
