package com.universite.service.impl;

import com.universite.entity.Partenaire;
import com.universite.entity.Stage;
import com.universite.repository.PartenaireRepository;
import com.universite.repository.StageRepository;
import com.universite.service.InsertionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InsertionServiceImpl implements InsertionService {

    private final StageRepository stageRepository;
    private final PartenaireRepository partenaireRepository;

    @Override
    public Stage createStage(Stage stage) {
        return stageRepository.save(stage);
    }

    @Override
    public List<Stage> getAllStages() {
        return stageRepository.findAll();
    }

    @Override
    public Stage updateStage(Long id, Stage stage) {
        Stage existing = stageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage introuvable avec id: " + id));

        existing.setEntreprise(stage.getEntreprise());
        existing.setDateDebut(stage.getDateDebut());
        existing.setDateFin(stage.getDateFin());
        existing.setRapportStageUrl(stage.getRapportStageUrl());
        existing.setEvaluation(stage.getEvaluation());
        existing.setStatutInsertion(stage.getStatutInsertion());
        existing.setEtudiant(stage.getEtudiant());

        return stageRepository.save(existing);
    }

    @Override
    public void deleteStage(Long id) {
        stageRepository.deleteById(id);
    }

    @Override
    public Partenaire createPartenaire(Partenaire partenaire) {
        return partenaireRepository.save(partenaire);
    }

    @Override
    public List<Partenaire> getAllPartenaires() {
        return partenaireRepository.findAll();
    }

    @Override
    public Partenaire updatePartenaire(Long id, Partenaire partenaire) {
        Partenaire existing = partenaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partenaire introuvable avec id: " + id));

        existing.setNom(partenaire.getNom());
        existing.setTypePartenaire(partenaire.getTypePartenaire());
        existing.setContactNom(partenaire.getContactNom());
        existing.setContactEmail(partenaire.getContactEmail());
        existing.setContactTelephone(partenaire.getContactTelephone());
        existing.setDescription(partenaire.getDescription());

        return partenaireRepository.save(existing);
    }

    @Override
    public void deletePartenaire(Long id) {
        partenaireRepository.deleteById(id);
    }

    @Override
    public Map<String, Long> getStatistiquesInsertion() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("autoEmploi", stageRepository.countByStatutInsertionIgnoreCase("AUTO_EMPLOI"));
        stats.put("emploiSalarie", stageRepository.countByStatutInsertionIgnoreCase("EMPLOI_SALARIE"));
        return stats;
    }
}
