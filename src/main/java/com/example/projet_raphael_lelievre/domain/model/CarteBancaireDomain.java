package com.example.projet_raphael_lelievre.domain.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarteBancaireDomain {

    private Long id;
    private String numeroCarte;
    private LocalDate dateExpiration;
    private String cryptogramme;
    private Boolean active;
    private Long compteId;
}
