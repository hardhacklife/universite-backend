package com.universite.controller;

import com.universite.entity.Formation;
import com.universite.entity.Matiere;
import com.universite.file.FileStorageService;
import com.universite.service.FormationService;
import com.universite.service.MatiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
@RequiredArgsConstructor
public class FormationController {

    private final FormationService formationService;
    private final MatiereService matiereService;
    private final FileStorageService fileStorageService;

    @PostMapping
    public Formation ajouterFormation(@RequestBody Formation formation) {
        return formationService.ajouterFormation(formation);
    }

    @GetMapping
    public List<Formation> getAllFormations() {
        return formationService.getAllFormations();
    }

    @PutMapping("/{id}")
    public Formation modifierFormation(@PathVariable Long id, @RequestBody Formation formation) {
        return formationService.modifierFormation(id, formation);
    }

    @DeleteMapping("/{id}")
    public void supprimerFormation(@PathVariable Long id) {
        formationService.supprimerFormation(id);
    }

    @PostMapping("/{formationId}/matieres")
    public Matiere ajouterMatiere(@PathVariable Long formationId, @RequestBody Matiere matiere) {
        return matiereService.ajouterMatiere(formationId, matiere);
    }

    @GetMapping("/matieres")
    public List<Matiere> getAllMatieres() {
        return matiereService.getAllMatieres();
    }

    @GetMapping("/{formationId}/matieres")
    public List<Matiere> getMatieresByFormation(@PathVariable Long formationId) {
        return matiereService.getMatieresByFormation(formationId);
    }

    @DeleteMapping("/matieres/{id}")
    public void supprimerMatiere(@PathVariable Long id) {
        matiereService.supprimerMatiere(id);
    }

    @PostMapping("/matieres/{matiereId}/upload-pdf")
    public Matiere uploadPdfMatiere(
            @PathVariable Long matiereId,
            @RequestParam("type") String type,
            @RequestParam("file") MultipartFile file
    ) {
        String fileName = fileStorageService.storeFile(file);
        String fileUrl = "http://localhost:8080/uploads/" + fileName;
        return matiereService.updatePdfLink(matiereId, type, fileUrl);
    }
}
