package com.example.gestionecole.controller;

import com.example.gestionecole.model.Etudiant;
import com.example.gestionecole.service.EtudiantService;
import com.example.gestionecole.service.FiliereService;
import com.example.gestionecole.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final FiliereService filiereService;
    private final NoteService noteService;

    public EtudiantController(EtudiantService etudiantService, FiliereService filiereService,
                              NoteService noteService) {
        this.etudiantService = etudiantService;
        this.filiereService = filiereService;
        this.noteService = noteService;
    }

    // ---------- Tous les connectés ----------

    // /etudiants?motCle=diarra&filiereId=1
    @GetMapping
    public String liste(@RequestParam(required = false) String motCle,
                        @RequestParam(required = false) Long filiereId,
                        Model model) {
        model.addAttribute("etudiants", etudiantService.rechercher(motCle, filiereId));
        model.addAttribute("filieres", filiereService.listerTout());
        model.addAttribute("motCle", motCle);
        model.addAttribute("filiereId", filiereId);
        return "etudiants/liste";
    }

    @GetMapping("/{id}/bulletin")
    public String bulletin(@PathVariable Long id, Model model) {
        model.addAttribute("bulletin", noteService.bulletin(etudiantService.trouverParId(id)));
        return "etudiants/bulletin";
    }

    // ---------- ADMIN (voir SecurityConfig) ----------

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("filieres", filiereService.listerTout());
        return "etudiants/formulaire";
    }

    @GetMapping("/{id}/modifier")
    public String formulaireModification(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.trouverParId(id));
        model.addAttribute("filieres", filiereService.listerTout());
        return "etudiants/formulaire";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@Valid @ModelAttribute("etudiant") Etudiant etudiant,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirect) {
        if (etudiantService.matriculeDejaUtilise(etudiant)) {
            result.rejectValue("matricule", "matricule.existe", "Ce matricule est déjà attribué");
        }
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.listerTout());
            return "etudiants/formulaire";
        }
        etudiantService.enregistrer(etudiant);
        redirect.addFlashAttribute("succes", "Étudiant " + etudiant.getNomComplet() + " enregistré.");
        return "redirect:/etudiants";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        etudiantService.supprimer(id);
        redirect.addFlashAttribute("succes", "Étudiant et ses notes supprimés.");
        return "redirect:/etudiants";
    }
}
