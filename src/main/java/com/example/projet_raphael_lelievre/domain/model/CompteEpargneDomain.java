package com.example.projet_raphael_lelievre.domain.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CompteEpargneDomain extends CompteDomain {

    private Double tauxRemuneration;

    @Override
    public String getType() {
        return "CompteEpargne";
    }

    @Override
    protected boolean peutDebiter(Double montant) {
        return getSolde() - montant >= 0;
    }

    @Override
    protected String getMessageSoldeInsuffisant() {
        return "Solde insuffisant";
    }
}
