package com.universite.repository;

import com.universite.entity.DocumentAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentAdministratifRepository extends JpaRepository<DocumentAdministratif, Long> {
}
