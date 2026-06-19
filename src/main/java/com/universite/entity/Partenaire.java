package com.universite.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "partenaires")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Partenaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String typePartenaire; // ENTREPRISE, ORGANISATION, INSTITUTION

    private String contactNom;

    private String contactEmail;

    private String contactTelephone;

    @Column(length = 2000)
    private String description;
}
