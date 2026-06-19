package com.universite.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "personnels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Personnel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    private String telephone;

    private String email;

    @NotBlank
    private String fonction;

    private LocalDate dateRecrutement;

    private String typePersonnel; // ADMINISTRATIF, ENSEIGNANT, TUTEUR

    private String grade;

    private String specialite;

    private String departement;
}
