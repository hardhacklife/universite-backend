package com.universite.controller;

import com.universite.entity.Communication;
import com.universite.service.CommunicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communications")
@RequiredArgsConstructor
public class CommunicationController {

    private final CommunicationService communicationService;

    @PostMapping
    public Communication create(@RequestBody Communication communication) {
        return communicationService.create(communication);
    }

    @GetMapping
    public List<Communication> getAll() {
        return communicationService.getAll();
    }

    @GetMapping("/{id}")
    public Communication getById(@PathVariable Long id) {
        return communicationService.getById(id);
    }

    @PutMapping("/{id}")
    public Communication update(@PathVariable Long id, @RequestBody Communication communication) {
        return communicationService.update(id, communication);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        communicationService.delete(id);
    }
}
