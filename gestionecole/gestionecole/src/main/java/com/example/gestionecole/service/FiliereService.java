package com.example.gestionecole.service;

import com.example.gestionecole.dto.EffectifFiliere;
import com.example.gestionecole.model.Filiere;
import com.example.gestionecole.repository.EtudiantRepository;
import com.example.gestionecole.repository.FiliereRepository;
import com.example.gestionecole.repository.MatiereRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {

    private final FiliereRepository filiereRepository;
    private final EtudiantRepository etudiantRepository;
    private final MatiereRepository matiereRepository;

    public FiliereService(FiliereRepository filiereRepository, EtudiantRepository etudiantRepository,
                          MatiereRepository matiereRepository) {
        this.filiereRepository = filiereRepository;
        this.etudiantRepository = etudiantRepository;
        this.matiereRepository = matiereRepository;
    }

    public List<Filiere> listerTout() {
        return filiereRepository.findAll(Sort.by("nom"));
    }

    public Filiere trouverParId(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable (id = " + id + ")"));
    }

    public Filiere enregistrer(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    /** Vrai si une AUTRE filière utilise déjà ce code. */
    public boolean codeDejaUtilise(Filiere filiere) {
        if (filiere.getCode() == null || filiere.getCode().isBlank()) {
            return false;
        }
        return filiereRepository.findByCodeIgnoreCase(filiere.getCode().trim())
                .map(existante -> !existante.getId().equals(filiere.getId()))
                .orElse(false);
    }

    public void supprimer(Long id) {
        if (etudiantRepository.existsByFiliereId(id)) {
            throw new IllegalStateException("Impossible : des étudiants sont inscrits dans cette filière.");
        }
        if (matiereRepository.existsByFiliereId(id)) {
            throw new IllegalStateException("Impossible : des matières sont rattachées à cette filière.");
        }
        filiereRepository.deleteById(id);
    }

    public long compter() {
        return filiereRepository.count();
    }

    /** Nombre d'étudiants par filière (tableau de bord). */
    public List<EffectifFiliere> effectifs() {
        return listerTout().stream()
                .map(f -> new EffectifFiliere(f, etudiantRepository.countByFiliereId(f.getId())))
                .toList();
    }
}
