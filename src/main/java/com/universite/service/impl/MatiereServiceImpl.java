package com.universite.service.impl;

import com.universite.entity.Formation;
import com.universite.entity.Matiere;
import com.universite.repository.FormationRepository;
import com.universite.repository.MatiereRepository;
import com.universite.service.MatiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatiereServiceImpl implements MatiereService {

    private final MatiereRepository matiereRepository;
    private final FormationRepository formationRepository;

    @Override
    public Matiere ajouterMatiere(Long formationId, Matiere matiere) {
        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        matiere.setId(null);
        matiere.setFormation(formation);

        return matiereRepository.save(matiere);
    }

    @Override
    public List<Matiere> getAllMatieres() {
        return matiereRepository.findAll();
    }

    @Override
    public List<Matiere> getMatieresByFormation(Long formationId) {
        return matiereRepository.findByFormationId(formationId);
    }

    @Override
    public Matiere updatePdfLink(Long matiereId, String type, String fileUrl) {
        Matiere matiere = matiereRepository.findById(matiereId)
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));

        if ("cours".equalsIgnoreCase(type)) {
            matiere.setLienPdfCours(fileUrl);
        } else if ("td".equalsIgnoreCase(type)) {
            matiere.setLienPdfTd(fileUrl);
        } else {
            throw new RuntimeException("Type invalide. Utilisez 'cours' ou 'td'.");
        }

        return matiereRepository.save(matiere);
    }

    @Override
    public void supprimerMatiere(Long id) {
        Matiere matiere = matiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));
        matiereRepository.delete(matiere);
    }
}
