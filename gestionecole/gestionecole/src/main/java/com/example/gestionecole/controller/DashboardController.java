package com.example.gestionecole.controller;

import com.example.gestionecole.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EtudiantService etudiantService;
    private final FiliereService filiereService;
    private final MatiereService matiereService;
    private final NoteService noteService;

    public DashboardController(EtudiantService etudiantService, FiliereService filiereService,
                               MatiereService matiereService, NoteService noteService) {
        this.etudiantService = etudiantService;
        this.filiereService = filiereService;
        this.matiereService = matiereService;
        this.noteService = noteService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("nbEtudiants", etudiantService.compter());
        model.addAttribute("nbFilieres", filiereService.compter());
        model.addAttribute("nbMatieres", matiereService.compter());
        model.addAttribute("nbNotes", noteService.compter());
        model.addAttribute("effectifs", filiereService.effectifs());
        model.addAttribute("dernieresNotes", noteService.dernieres());
        return "dashboard";
    }
}
