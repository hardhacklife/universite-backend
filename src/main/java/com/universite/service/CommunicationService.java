package com.universite.service;

import com.universite.entity.Communication;

import java.util.List;

public interface CommunicationService {

    Communication create(Communication communication);

    List<Communication> getAll();

    Communication getById(Long id);

    Communication update(Long id, Communication communication);

    void delete(Long id);
}
