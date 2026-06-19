package com.universite.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "stages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entreprise;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String rapportStageUrl;

    private String evaluation;

    private String statutInsertion; // AUTO_EMPLOI, EMPLOI_SALARIE, EN_RECHERCHE

    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;
}
