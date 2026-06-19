package com.universite.service.impl;

import com.universite.entity.Budget;
import com.universite.entity.DocumentAdministratif;
import com.universite.entity.Partenaire;
import com.universite.entity.Personnel;
import com.universite.entity.Stage;
import com.universite.repository.BudgetRepository;
import com.universite.repository.DocumentAdministratifRepository;
import com.universite.repository.PartenaireRepository;
import com.universite.repository.PersonnelRepository;
import com.universite.repository.StageRepository;
import com.universite.service.AdministrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AdministrationServiceImpl implements AdministrationService {

    private final DocumentAdministratifRepository documentRepository;
    private final BudgetRepository budgetRepository;
    private final PersonnelRepository personnelRepository;
    private final PartenaireRepository partenaireRepository;
    private final StageRepository stageRepository;

    @Override
    public DocumentAdministratif createDocument(DocumentAdministratif document) {
        return documentRepository.save(document);
    }

    @Override
    public List<DocumentAdministratif> getAllDocuments() {
        return documentRepository.findAll();
    }

    @Override
    public DocumentAdministratif updateDocument(Long id, DocumentAdministratif document) {
        DocumentAdministratif existing = documentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Document administratif introuvable avec id: " + id));

        existing.setTitre(document.getTitre());
        existing.setType(document.getType());
        existing.setDateDocument(document.getDateDocument());
        existing.setDescription(document.getDescription());
        existing.setFichierUrl(document.getFichierUrl());

        return documentRepository.save(existing);
    }

    @Override
    public DocumentAdministratif getDocumentById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Document administratif introuvable avec id: " + id));
    }

    @Override
    public void deleteDocument(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new NoSuchElementException("Document administratif introuvable avec id: " + id);
        }
        documentRepository.deleteById(id);
    }

    @Override
    public Budget createBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    @Override
    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    @Override
    public Budget updateBudget(Long id, Budget budget) {
        Budget existing = budgetRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Budget introuvable avec id: " + id));

        existing.setAnneeBudgetaire(budget.getAnneeBudgetaire());
        existing.setProjetBudget(budget.getProjetBudget());
        existing.setNoteOrientation(budget.getNoteOrientation());
        existing.setBudgetPrevu(budget.getBudgetPrevu());
        existing.setBudgetRealise(budget.getBudgetRealise());

        return budgetRepository.save(existing);
    }

    @Override
    public Budget getBudgetById(Long id) {
        return budgetRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Budget introuvable avec id: " + id));
    }

    @Override
    public void deleteBudget(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new NoSuchElementException("Budget introuvable avec id: " + id);
        }
        budgetRepository.deleteById(id);
    }

    @Override
    public Personnel createPersonnel(Personnel personnel) {
        return personnelRepository.save(personnel);
    }

    @Override
    public List<Personnel> getAllPersonnel() {
        return personnelRepository.findAll();
    }

    @Override
    public Personnel updatePersonnel(Long id, Personnel personnel) {
        Personnel existing = personnelRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Personnel introuvable avec id: " + id));

        existing.setNom(personnel.getNom());
        existing.setPrenom(personnel.getPrenom());
        existing.setTelephone(personnel.getTelephone());
        existing.setEmail(personnel.getEmail());
        existing.setFonction(personnel.getFonction());
        existing.setDateRecrutement(personnel.getDateRecrutement());
        existing.setTypePersonnel(personnel.getTypePersonnel());
        existing.setGrade(personnel.getGrade());
        existing.setSpecialite(personnel.getSpecialite());
        existing.setDepartement(personnel.getDepartement());

        return personnelRepository.save(existing);
    }

    @Override
    public Personnel getPersonnelById(Long id) {
        return personnelRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Personnel introuvable avec id: " + id));
    }

    @Override
    public void deletePersonnel(Long id) {
        if (!personnelRepository.existsById(id)) {
            throw new NoSuchElementException("Personnel introuvable avec id: " + id);
        }
        personnelRepository.deleteById(id);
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
                .orElseThrow(() -> new NoSuchElementException("Partenaire introuvable avec id: " + id));

        existing.setNom(partenaire.getNom());
        existing.setTypePartenaire(partenaire.getTypePartenaire());
        existing.setContactNom(partenaire.getContactNom());
        existing.setContactEmail(partenaire.getContactEmail());
        existing.setContactTelephone(partenaire.getContactTelephone());
        existing.setDescription(partenaire.getDescription());

        return partenaireRepository.save(existing);
    }

    @Override
    public Partenaire getPartenaireById(Long id) {
        return partenaireRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Partenaire introuvable avec id: " + id));
    }

    @Override
    public void deletePartenaire(Long id) {
        if (!partenaireRepository.existsById(id)) {
            throw new NoSuchElementException("Partenaire introuvable avec id: " + id);
        }
        partenaireRepository.deleteById(id);
    }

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
                .orElseThrow(() -> new NoSuchElementException("Stage introuvable avec id: " + id));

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
    public Stage getStageById(Long id) {
        return stageRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Stage introuvable avec id: " + id));
    }

    @Override
    public void deleteStage(Long id) {
        if (!stageRepository.existsById(id)) {
            throw new NoSuchElementException("Stage introuvable avec id: " + id);
        }
        stageRepository.deleteById(id);
    }
}
