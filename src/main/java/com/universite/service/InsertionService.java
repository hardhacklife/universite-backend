package com.universite.service;

import com.universite.entity.Partenaire;
import com.universite.entity.Stage;

import java.util.List;
import java.util.Map;

public interface InsertionService {

    Stage createStage(Stage stage);
    List<Stage> getAllStages();
    Stage updateStage(Long id, Stage stage);
    void deleteStage(Long id);

    Partenaire createPartenaire(Partenaire partenaire);
    List<Partenaire> getAllPartenaires();
    Partenaire updatePartenaire(Long id, Partenaire partenaire);
    void deletePartenaire(Long id);

    Map<String, Long> getStatistiquesInsertion();
}
