package com.universite.service.impl;

import com.universite.dto.FiliereRequest;
import com.universite.dto.FiliereResponse;
import com.universite.entity.Filiere;
import com.universite.repository.FiliereRepository;
import com.universite.service.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FiliereServiceImpl implements FiliereService {

    private final FiliereRepository filiereRepository;

    @Override
    public FiliereResponse create(FiliereRequest request) {

        String nom = request.getNom() == null ? "" : request.getNom().trim();
        String description = request.getDescription() == null ? "" : request.getDescription().trim();

        if (nom.isBlank()) {
            throw new RuntimeException("Le nom de la filière est obligatoire");
        }

        filiereRepository.findByNomIgnoreCase(nom)
                .ifPresent(existing -> {
                    throw new RuntimeException("Une filière avec ce nom existe déjà");
                });

        Filiere filiere = Filiere.builder()
                .nom(nom)
                .description(description)
                .build();

        filiereRepository.save(filiere);

        return mapToResponse(filiere);
    }

    @Override
    public List<FiliereResponse> getAll() {

        return filiereRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public FiliereResponse getById(Long id) {

        Filiere filiere = filiereRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Filière introuvable")
                );

        return mapToResponse(filiere);
    }

    @Override
    public FiliereResponse update(Long id, FiliereRequest request) {

        Filiere filiere = filiereRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Filière introuvable")
                );

        String nom = request.getNom() == null ? "" : request.getNom().trim();
        String description = request.getDescription() == null ? "" : request.getDescription().trim();

        if (nom.isBlank()) {
            throw new RuntimeException("Le nom de la filière est obligatoire");
        }

        filiereRepository.findByNomIgnoreCase(nom)
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new RuntimeException("Une filière avec ce nom existe déjà");
                    }
                });

        filiere.setNom(nom);
        filiere.setDescription(description);

        filiereRepository.save(filiere);

        return mapToResponse(filiere);
    }

    @Override
    public void delete(Long id) {

        Filiere filiere = filiereRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Filière introuvable")
                );

        filiereRepository.delete(filiere);
    }

    private FiliereResponse mapToResponse(Filiere filiere) {

        return FiliereResponse.builder()
                .id(filiere.getId())
                .nom(filiere.getNom())
                .description(filiere.getDescription())
                .build();
    }
}
