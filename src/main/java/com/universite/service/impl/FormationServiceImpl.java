package com.universite.service.impl;

import com.universite.entity.Formation;
import com.universite.repository.FormationRepository;
import com.universite.service.FormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FormationServiceImpl implements FormationService {

    private final FormationRepository formationRepository;

    @Override
    public Formation ajouterFormation(Formation formation) {
        return formationRepository.save(formation);
    }

    @Override
    public List<Formation> getAllFormations() {
        return formationRepository.findAllWithMatieres();
    }

    @Override
    public Formation modifierFormation(Long id, Formation formation) {
        Formation existing = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        existing.setNom(formation.getNom());
        existing.setTypeFormation(formation.getTypeFormation());
        existing.setType(formation.getType());
        existing.setNiveau(formation.getNiveau());
        existing.setDateDebut(formation.getDateDebut());
        existing.setDateFin(formation.getDateFin());
        existing.setMontant(formation.getMontant());
        existing.setMontantFinancement(formation.getMontantFinancement());
        existing.setTypeFinancement(formation.getTypeFinancement());
        existing.setNombreFormesHommes(formation.getNombreFormesHommes());
        existing.setNombreFormesFemmes(formation.getNombreFormesFemmes());
        existing.setFiliere(formation.getFiliere());

        return formationRepository.save(existing);
    }

    @Override
    public void supprimerFormation(Long id) {
        Formation existing = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        formationRepository.delete(existing);
    }
}

