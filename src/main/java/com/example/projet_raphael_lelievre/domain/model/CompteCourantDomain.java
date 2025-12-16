package com.example.projet_raphael_lelievre.domain.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CompteCourantDomain extends CompteDomain {

    private Double decouvertAutorise;

    @Override
    public String getType() {
        return "CompteCourant";
    }

    @Override
    protected boolean peutDebiter(Double montant) {
        return getSolde() - montant >= -decouvertAutorise;
    }

    @Override
    protected String getMessageSoldeInsuffisant() {
        return "Découvert dépassé";
    }
}
