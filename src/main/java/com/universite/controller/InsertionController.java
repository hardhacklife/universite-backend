package com.universite.controller;

import com.universite.entity.Partenaire;
import com.universite.entity.Stage;
import com.universite.service.InsertionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/insertion")
@RequiredArgsConstructor
public class InsertionController {

    private final InsertionService insertionService;

    // Stages
    @PostMapping("/stages")
    public Stage createStage(@RequestBody Stage stage) {
        return insertionService.createStage(stage);
    }

    @GetMapping("/stages")
    public List<Stage> getAllStages() {
        return insertionService.getAllStages();
    }

    @PutMapping("/stages/{id}")
    public Stage updateStage(@PathVariable Long id, @RequestBody Stage stage) {
        return insertionService.updateStage(id, stage);
    }

    @DeleteMapping("/stages/{id}")
    public void deleteStage(@PathVariable Long id) {
        insertionService.deleteStage(id);
    }

    // Partenaires
    @PostMapping("/partenaires")
    public Partenaire createPartenaire(@RequestBody Partenaire partenaire) {
        return insertionService.createPartenaire(partenaire);
    }

    @GetMapping("/partenaires")
    public List<Partenaire> getAllPartenaires() {
        return insertionService.getAllPartenaires();
    }

    @PutMapping("/partenaires/{id}")
    public Partenaire updatePartenaire(@PathVariable Long id, @RequestBody Partenaire partenaire) {
        return insertionService.updatePartenaire(id, partenaire);
    }

    @DeleteMapping("/partenaires/{id}")
    public void deletePartenaire(@PathVariable Long id) {
        insertionService.deletePartenaire(id);
    }

    // Statistiques insertion
    @GetMapping("/statistiques")
    public Map<String, Long> getStatistiques() {
        return insertionService.getStatistiquesInsertion();
    }
}
