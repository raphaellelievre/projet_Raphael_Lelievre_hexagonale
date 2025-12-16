package com.example.projet_raphael_lelievre.adapter.in.web.mapper;

import com.example.projet_raphael_lelievre.domain.model.CompteCourantDomain;
import com.example.projet_raphael_lelievre.domain.model.CompteDomain;
import com.example.projet_raphael_lelievre.domain.model.CompteEpargneDomain;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.CompteDTO;
import org.springframework.stereotype.Component;

@Component
public class CompteWebMapper {

    public CompteDTO toDTO(CompteDomain domain) {
        CompteDTO.CompteDTOBuilder builder = CompteDTO.builder()
            .id(domain.getId())
            .numeroCompte(domain.getNumeroCompte())
            .solde(domain.getSolde())
            .dateOuverture(domain.getDateOuverture())
            .type(domain.getType())
            .clientId(domain.getClientId());

        if (domain instanceof CompteCourantDomain) {
            builder.decouvertAutorise(((CompteCourantDomain) domain).getDecouvertAutorise());
        } else if (domain instanceof CompteEpargneDomain) {
            builder.tauxRemuneration(((CompteEpargneDomain) domain).getTauxRemuneration());
        }

        return builder.build();
    }

    public CompteDomain toDomain(CompteDTO dto) {
        if ("CompteCourant".equals(dto.getType())) {
            return CompteCourantDomain.builder()
                .id(dto.getId())
                .numeroCompte(dto.getNumeroCompte())
                .solde(dto.getSolde())
                .dateOuverture(dto.getDateOuverture())
                .clientId(dto.getClientId())
                .decouvertAutorise(dto.getDecouvertAutorise())
                .build();
        } else {
            return CompteEpargneDomain.builder()
                .id(dto.getId())
                .numeroCompte(dto.getNumeroCompte())
                .solde(dto.getSolde())
                .dateOuverture(dto.getDateOuverture())
                .clientId(dto.getClientId())
                .tauxRemuneration(dto.getTauxRemuneration())
                .build();
        }
    }
}
