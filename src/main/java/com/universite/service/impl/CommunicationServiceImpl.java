package com.universite.service.impl;

import com.universite.entity.Communication;
import com.universite.repository.CommunicationRepository;
import com.universite.service.CommunicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommunicationServiceImpl implements CommunicationService {

    private final CommunicationRepository communicationRepository;

    @Override
    public Communication create(Communication communication) {
        return communicationRepository.save(communication);
    }

    @Override
    public List<Communication> getAll() {
        return communicationRepository.findAll();
    }

    @Override
    public Communication getById(Long id) {
        return communicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Communication introuvable"));
    }

    @Override
    public Communication update(Long id, Communication communication) {
        Communication existing = getById(id);

        existing.setTitre(communication.getTitre());
        existing.setType(communication.getType());
        existing.setDate(communication.getDate());
        existing.setAuteur(communication.getAuteur());
        existing.setContenu(communication.getContenu());

        return communicationRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Communication existing = getById(id);
        communicationRepository.delete(existing);
    }
}
