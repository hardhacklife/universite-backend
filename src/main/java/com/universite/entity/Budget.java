package com.universite.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "budgets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Integer anneeBudgetaire;

    @Column(length = 2000)
    private String projetBudget;

    @Column(length = 2000)
    private String noteOrientation;

    private BigDecimal budgetPrevu;

    private BigDecimal budgetRealise;
}
