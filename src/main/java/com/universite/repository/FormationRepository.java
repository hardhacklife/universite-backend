package com.universite.repository;

import com.universite.entity.Formation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FormationRepository extends JpaRepository<Formation, Long> {

    @EntityGraph(attributePaths = {"matieres", "filiere"})
    @Query("select distinct f from Formation f left join fetch f.matieres left join fetch f.filiere")
    List<Formation> findAllWithMatieres();
}
