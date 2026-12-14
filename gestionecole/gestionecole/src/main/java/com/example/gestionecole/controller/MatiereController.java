package com.example.gestionecole.controller;

import com.example.gestionecole.model.Matiere;
import com.example.gestionecole.service.FiliereService;
import com.example.gestionecole.service.MatiereService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matieres")
public class MatiereController {

    private final MatiereService matiereService;
    private final FiliereService filiereService;

    public MatiereController(MatiereService matiereService, FiliereService filiereService) {
        this.matiereService = matiereService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("matieres", matiereService.listerTout());
        return "matieres/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("matiere", new Matiere());
        model.addAttribute("filieres", filiereService.listerTout());
        return "matieres/formulaire";
    }

    @GetMapping("/{id}/modifier")
    public String formulaireModification(@PathVariable Long id, Model model) {
        model.addAttribute("matiere", matiereService.trouverParId(id));
        model.addAttribute("filieres", filiereService.listerTout());
        return "matieres/formulaire";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@Valid @ModelAttribute("matiere") Matiere matiere,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.listerTout());
            return "matieres/formulaire";
        }
        matiereService.enregistrer(matiere);
        redirect.addFlashAttribute("succes", "Matière « " + matiere.getNom() + " » enregistrée.");
        return "redirect:/matieres";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            matiereService.supprimer(id);
            redirect.addFlashAttribute("succes", "Matière supprimée.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("erreur", e.getMessage());
        }
        return "redirect:/matieres";
    }
}
