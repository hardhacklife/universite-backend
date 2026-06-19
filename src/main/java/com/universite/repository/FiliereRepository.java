package com.universite.repository;

import com.universite.entity.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FiliereRepository
        extends JpaRepository<Filiere, Long> {

    Optional<Filiere> findByNomIgnoreCase(String nom);

    boolean existsByNomIgnoreCase(String nom);
}
