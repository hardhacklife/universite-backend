package com.universite.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "formations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String typeFormation;

    // Champ aligné frontend
    private String type;

    private String niveau;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private BigDecimal montant;

    // Champ aligné frontend
    private BigDecimal montantFinancement;

    private String typeFinancement;

    private Integer nombreFormesHommes;

    private Integer nombreFormesFemmes;

    // =========================
    // RELATION FILIERE
    // =========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filiere_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "formations"})
    private Filiere filiere;

    // =========================
    // RELATION ETUDIANTS
    // =========================

    @OneToMany(mappedBy = "formation")
    @JsonIgnore
    private List<Etudiant> etudiants;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @Builder.Default
    private List<Matiere> matieres = new ArrayList<>();
}

