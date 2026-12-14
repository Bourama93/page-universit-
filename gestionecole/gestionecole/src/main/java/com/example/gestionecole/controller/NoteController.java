package com.example.gestionecole.controller;

import com.example.gestionecole.dto.NoteForm;
import com.example.gestionecole.model.Etudiant;
import com.example.gestionecole.model.TypeEvaluation;
import com.example.gestionecole.service.EtudiantService;
import com.example.gestionecole.service.FiliereService;
import com.example.gestionecole.service.MatiereService;
import com.example.gestionecole.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;
    private final EtudiantService etudiantService;
    private final MatiereService matiereService;
    private final FiliereService filiereService;

    public NoteController(NoteService noteService, EtudiantService etudiantService,
                          MatiereService matiereService, FiliereService filiereService) {
        this.noteService = noteService;
        this.etudiantService = etudiantService;
        this.matiereService = matiereService;
        this.filiereService = filiereService;
    }

    // /notes  ou  /notes?filiereId=1
    @GetMapping
    public String liste(@RequestParam(required = false) Long filiereId, Model model) {
        model.addAttribute("notes", noteService.lister(filiereId));
        model.addAttribute("filieres", filiereService.listerTout());
        model.addAttribute("filiereId", filiereId);
        return "notes/liste";
    }

    // /notes/nouveau?etudiantId=1&matiereId=3&type=EXAMEN  (matiere et type facultatifs)
    @GetMapping("/nouveau")
    public String formulaire(@RequestParam Long etudiantId,
                             @RequestParam(required = false) Long matiereId,
                             @RequestParam(required = false) TypeEvaluation type,
                             Model model) {
        NoteForm form = new NoteForm();
        form.setEtudiantId(etudiantId);
        form.setMatiereId(matiereId);
        form.setType(type != null ? type : TypeEvaluation.DEVOIR);

        // Si la note existe déjà, on pré-remplit sa valeur (correction)
        if (matiereId != null) {
            noteService.trouver(etudiantId, matiereId, form.getType())
                    .ifPresent(n -> form.setValeur(n.getValeur()));
        }
        model.addAttribute("form", form);
        preparerFormulaire(etudiantId, model);
        return "notes/formulaire";
    }

    @PostMapping("/nouveau")
    public String enregistrer(@Valid @ModelAttribute("form") NoteForm form,
                              BindingResult result,
                              Model model,
                              Principal principal,
                              RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                boolean nouvelle = noteService.enregistrer(form, principal.getName());
                redirect.addFlashAttribute("succes", nouvelle ? "Note enregistrée." : "Note corrigée.");
                return "redirect:/etudiants/" + form.getEtudiantId() + "/bulletin";
            } catch (IllegalStateException e) {
                result.rejectValue("matiereId", "matiere.invalide", e.getMessage());
            }
        }
        preparerFormulaire(form.getEtudiantId(), model);
        return "notes/formulaire";
    }

    // ADMIN uniquement (SecurityConfig)
    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        noteService.supprimer(id);
        redirect.addFlashAttribute("succes", "Note supprimée.");
        return "redirect:/notes";
    }

    // L'étudiant, SES matières (celles de sa filière) et les types d'évaluation
    private void preparerFormulaire(Long etudiantId, Model model) {
        Etudiant etudiant = etudiantService.trouverParId(etudiantId);
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("matieres", matiereService.parFiliere(etudiant.getFiliere().getId()));
        model.addAttribute("types", TypeEvaluation.values());
    }
}
