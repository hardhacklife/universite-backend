package com.universite.service;

import com.universite.entity.Budget;
import com.universite.entity.DocumentAdministratif;
import com.universite.entity.Partenaire;
import com.universite.entity.Personnel;
import com.universite.entity.Stage;

import java.util.List;

public interface AdministrationService {

    // Documents administratifs
    DocumentAdministratif createDocument(DocumentAdministratif document);
    List<DocumentAdministratif> getAllDocuments();
    DocumentAdministratif updateDocument(Long id, DocumentAdministratif document);
    DocumentAdministratif getDocumentById(Long id);
    void deleteDocument(Long id);

    // Budgets
    Budget createBudget(Budget budget);
    List<Budget> getAllBudgets();
    Budget getBudgetById(Long id);
    Budget updateBudget(Long id, Budget budget);
    void deleteBudget(Long id);

    // Personnel
    Personnel createPersonnel(Personnel personnel);
    List<Personnel> getAllPersonnel();
    Personnel getPersonnelById(Long id);
    Personnel updatePersonnel(Long id, Personnel personnel);
    void deletePersonnel(Long id);

    // Partenaires
    Partenaire createPartenaire(Partenaire partenaire);
    List<Partenaire> getAllPartenaires();
    Partenaire getPartenaireById(Long id);
    Partenaire updatePartenaire(Long id, Partenaire partenaire);
    void deletePartenaire(Long id);

    // Stages
    Stage createStage(Stage stage);
    List<Stage> getAllStages();
    Stage getStageById(Long id);
    Stage updateStage(Long id, Stage stage);
    void deleteStage(Long id);
}
