package com.example.projet_raphael_lelievre.domain.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class CompteDomain {

    private Long id;
    private String numeroCompte;
    private Double solde;
    private LocalDate dateOuverture;
    private Long clientId;

    public abstract String getType();
    
    public void crediter(Double montant) {
        if (montant == null || montant <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }
        this.solde += montant;
    }
    
    public void debiter(Double montant) {
        if (montant == null || montant <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }
        if (!peutDebiter(montant)) {
            throw new IllegalStateException(getMessageSoldeInsuffisant());
        }
        this.solde -= montant;
    }
    
    protected abstract boolean peutDebiter(Double montant);
    protected abstract String getMessageSoldeInsuffisant();
}
