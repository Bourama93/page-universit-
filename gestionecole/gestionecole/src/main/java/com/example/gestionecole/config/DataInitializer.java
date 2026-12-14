package com.example.gestionecole.config;

import com.example.gestionecole.model.*;
import com.example.gestionecole.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final FiliereRepository filiereRepository;
    private final MatiereRepository matiereRepository;
    private final EtudiantRepository etudiantRepository;
    private final NoteRepository noteRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UtilisateurRepository utilisateurRepository, FiliereRepository filiereRepository,
                           MatiereRepository matiereRepository, EtudiantRepository etudiantRepository,
                           NoteRepository noteRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.filiereRepository = filiereRepository;
        this.matiereRepository = matiereRepository;
        this.etudiantRepository = etudiantRepository;
        this.noteRepository = noteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (utilisateurRepository.count() > 0) {
            return;   // déjà initialisé
        }

        // ---- Comptes ----
        utilisateurRepository.save(new Utilisateur("Diallo", "Aissatou", "admin@ecole.ml",
                passwordEncoder.encode("admin123"), Role.ADMIN, true));
        Utilisateur prof = utilisateurRepository.save(new Utilisateur("Sidibé", "Bakary", "prof@ecole.ml",
                passwordEncoder.encode("prof123"), Role.ENSEIGNANT, true));

        // ---- Filières ----
        Filiere info = filiereRepository.save(new Filiere("INFO", "Informatique de gestion", "Développement et systèmes d'information"));
        Filiere compta = filiereRepository.save(new Filiere("COMPTA", "Comptabilité et finance", "Comptabilité, fiscalité, gestion"));

        // ---- Matières (nom, coefficient, filière) ----
        Matiere algo  = matiereRepository.save(new Matiere("Algorithmique", 4, info));
        Matiere java  = matiereRepository.save(new Matiere("Programmation Java", 4, info));
        Matiere bdd   = matiereRepository.save(new Matiere("Bases de données", 3, info));
        Matiere angI  = matiereRepository.save(new Matiere("Anglais", 2, info));
        matiereRepository.save(new Matiere("Comptabilité générale", 4, compta));
        matiereRepository.save(new Matiere("Mathématiques financières", 3, compta));
        matiereRepository.save(new Matiere("Droit des affaires", 2, compta));
        matiereRepository.save(new Matiere("Anglais", 2, compta));

        // ---- Étudiants ----
        Etudiant e1 = etudiantRepository.save(new Etudiant("INFO-2026-001", "Diarra", "Aminata", LocalDate.of(2005, 3, 12), info));
        Etudiant e2 = etudiantRepository.save(new Etudiant("INFO-2026-002", "Coulibaly", "Ousmane", LocalDate.of(2004, 11, 2), info));
        etudiantRepository.save(new Etudiant("INFO-2026-003", "Sangaré", "Fatoumata", LocalDate.of(2005, 7, 25), info));
        etudiantRepository.save(new Etudiant("INFO-2026-004", "Touré", "Ibrahim", LocalDate.of(2003, 1, 30), info));
        etudiantRepository.save(new Etudiant("COMPTA-2026-001", "Konaté", "Mariam", LocalDate.of(2004, 5, 18), compta));
        etudiantRepository.save(new Etudiant("COMPTA-2026-002", "Cissé", "Kadiatou", LocalDate.of(2005, 9, 9), compta));

        // ---- Quelques notes pour voir un bulletin ----
        noter(e1, algo, TypeEvaluation.DEVOIR, "15", prof);
        noter(e1, algo, TypeEvaluation.EXAMEN, "13.5", prof);
        noter(e1, java, TypeEvaluation.DEVOIR, "17", prof);
        noter(e1, java, TypeEvaluation.EXAMEN, "16", prof);
        noter(e1, bdd, TypeEvaluation.EXAMEN, "12", prof);
        noter(e1, angI, TypeEvaluation.DEVOIR, "14", prof);
        noter(e2, algo, TypeEvaluation.DEVOIR, "8", prof);
        noter(e2, algo, TypeEvaluation.EXAMEN, "9.5", prof);
        noter(e2, java, TypeEvaluation.EXAMEN, "11", prof);

        System.out.println(">>> Comptes : admin@ecole.ml / admin123  -  prof@ecole.ml / prof123");
    }

    private void noter(Etudiant e, Matiere m, TypeEvaluation type, String valeur, Utilisateur par) {
        Note n = new Note();
        n.setEtudiant(e);
        n.setMatiere(m);
        n.setType(type);
        n.setValeur(new BigDecimal(valeur));
        n.setDateSaisie(LocalDateTime.now());
        n.setSaisiePar(par);
        noteRepository.save(n);
    }
}
