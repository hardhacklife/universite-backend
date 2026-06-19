package com.universite.controller;

import com.universite.entity.Budget;
import com.universite.entity.DocumentAdministratif;
import com.universite.entity.Partenaire;
import com.universite.entity.Personnel;
import com.universite.entity.Stage;
import com.universite.service.AdministrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administration")
@RequiredArgsConstructor
public class AdministrationController {

    private final AdministrationService administrationService;

    // Documents administratifs
    @PostMapping("/documents")
    public DocumentAdministratif createDocument(@RequestBody DocumentAdministratif document) {
        return administrationService.createDocument(document);
    }

    @GetMapping("/documents")
    public List<DocumentAdministratif> getAllDocuments() {
        return administrationService.getAllDocuments();
    }

    @GetMapping("/documents/{id}")
    public DocumentAdministratif getDocumentById(@PathVariable Long id) {
        return administrationService.getDocumentById(id);
    }

    @PutMapping("/documents/{id}")
    public DocumentAdministratif updateDocument(@PathVariable Long id, @RequestBody DocumentAdministratif document) {
        return administrationService.updateDocument(id, document);
    }

    @DeleteMapping("/documents/{id}")
    public void deleteDocument(@PathVariable Long id) {
        administrationService.deleteDocument(id);
    }

    // Budgets
    @PostMapping("/budgets")
    public Budget createBudget(@RequestBody Budget budget) {
        return administrationService.createBudget(budget);
    }

    @GetMapping("/budgets")
    public List<Budget> getAllBudgets() {
        return administrationService.getAllBudgets();
    }

    @GetMapping("/budgets/{id}")
    public Budget getBudgetById(@PathVariable Long id) {
        return administrationService.getBudgetById(id);
    }

    @PutMapping("/budgets/{id}")
    public Budget updateBudget(@PathVariable Long id, @RequestBody Budget budget) {
        return administrationService.updateBudget(id, budget);
    }

    @DeleteMapping("/budgets/{id}")
    public void deleteBudget(@PathVariable Long id) {
        administrationService.deleteBudget(id);
    }

    // Personnel
    @PostMapping("/personnels")
    public Personnel createPersonnel(@RequestBody Personnel personnel) {
        return administrationService.createPersonnel(personnel);
    }

    @GetMapping("/personnels")
    public List<Personnel> getAllPersonnel() {
        return administrationService.getAllPersonnel();
    }

    @GetMapping("/personnels/{id}")
    public Personnel getPersonnelById(@PathVariable Long id) {
        return administrationService.getPersonnelById(id);
    }

    @PutMapping("/personnels/{id}")
    public Personnel updatePersonnel(@PathVariable Long id, @RequestBody Personnel personnel) {
        return administrationService.updatePersonnel(id, personnel);
    }

    @DeleteMapping("/personnels/{id}")
    public void deletePersonnel(@PathVariable Long id) {
        administrationService.deletePersonnel(id);
    }

    // Partenaires
    @PostMapping("/partenaires")
    public Partenaire createPartenaire(@RequestBody Partenaire partenaire) {
        return administrationService.createPartenaire(partenaire);
    }

    @GetMapping("/partenaires")
    public List<Partenaire> getAllPartenaires() {
        return administrationService.getAllPartenaires();
    }

    @GetMapping("/partenaires/{id}")
    public Partenaire getPartenaireById(@PathVariable Long id) {
        return administrationService.getPartenaireById(id);
    }

    @PutMapping("/partenaires/{id}")
    public Partenaire updatePartenaire(@PathVariable Long id, @RequestBody Partenaire partenaire) {
        return administrationService.updatePartenaire(id, partenaire);
    }

    @DeleteMapping("/partenaires/{id}")
    public void deletePartenaire(@PathVariable Long id) {
        administrationService.deletePartenaire(id);
    }

    // Stages
    @PostMapping("/stages")
    public Stage createStage(@RequestBody Stage stage) {
        return administrationService.createStage(stage);
    }

    @GetMapping("/stages")
    public List<Stage> getAllStages() {
        return administrationService.getAllStages();
    }

    @GetMapping("/stages/{id}")
    public Stage getStageById(@PathVariable Long id) {
        return administrationService.getStageById(id);
    }

    @PutMapping("/stages/{id}")
    public Stage updateStage(@PathVariable Long id, @RequestBody Stage stage) {
        return administrationService.updateStage(id, stage);
    }

    @DeleteMapping("/stages/{id}")
    public void deleteStage(@PathVariable Long id) {
        administrationService.deleteStage(id);
    }
}
