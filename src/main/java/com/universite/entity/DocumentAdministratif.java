package com.universite.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "documents_administratifs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titre;

    @NotBlank
    private String type; // COURRIER_ARRIVEE, COURRIER_DEPART, NOTE_SERVICE, NOTE_ADMINISTRATIVE, CIRCULAIRE

    @NotNull
    private LocalDate dateDocument;

    @Column(length = 2000)
    private String description;

    private String fichierUrl;
}
