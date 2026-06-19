package com.universite.service;

import com.universite.entity.Matiere;

import java.util.List;

public interface MatiereService {
    Matiere ajouterMatiere(Long formationId, Matiere matiere);

    List<Matiere> getAllMatieres();

    List<Matiere> getMatieresByFormation(Long formationId);

    Matiere updatePdfLink(Long matiereId, String type, String fileUrl);

    void supprimerMatiere(Long id);
}
