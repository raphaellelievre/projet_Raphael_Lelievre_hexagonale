package com.example.projet_raphael_lelievre.adapter.out.persistence.mapper;

import com.example.projet_raphael_lelievre.domain.model.CompteCourantDomain;
import com.example.projet_raphael_lelievre.domain.model.CompteDomain;
import com.example.projet_raphael_lelievre.domain.model.CompteEpargneDomain;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Client;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Compte;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.CompteCourant;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.CompteEpargne;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ComptePersistenceMapper {

    private final ClientRepository clientRepository;

    public Compte toEntity(CompteDomain domain) {
        Client client = clientRepository.findById(domain.getClientId())
            .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        if (domain instanceof CompteCourantDomain) {
            CompteCourantDomain ccDomain = (CompteCourantDomain) domain;
            CompteCourant compte = new CompteCourant();
            compte.setId(ccDomain.getId());
            compte.setNumeroCompte(ccDomain.getNumeroCompte());
            compte.setSolde(ccDomain.getSolde());
            compte.setDateOuverture(ccDomain.getDateOuverture());
            compte.setClient(client);
            compte.setDecouvertAutorise(ccDomain.getDecouvertAutorise());
            return compte;
        } else {
            CompteEpargneDomain ceDomain = (CompteEpargneDomain) domain;
            CompteEpargne compte = new CompteEpargne();
            compte.setId(ceDomain.getId());
            compte.setNumeroCompte(ceDomain.getNumeroCompte());
            compte.setSolde(ceDomain.getSolde());
            compte.setDateOuverture(ceDomain.getDateOuverture());
            compte.setClient(client);
            compte.setTauxRemuneration(ceDomain.getTauxRemuneration());
            return compte;
        }
    }

    public CompteDomain toDomain(Compte entity) {
        if (entity instanceof CompteCourant) {
            CompteCourant cc = (CompteCourant) entity;
            return CompteCourantDomain.builder()
                .id(cc.getId())
                .numeroCompte(cc.getNumeroCompte())
                .solde(cc.getSolde())
                .dateOuverture(cc.getDateOuverture())
                .clientId(cc.getClient().getId())
                .decouvertAutorise(cc.getDecouvertAutorise())
                .build();
        } else {
            CompteEpargne ce = (CompteEpargne) entity;
            return CompteEpargneDomain.builder()
                .id(ce.getId())
                .numeroCompte(ce.getNumeroCompte())
                .solde(ce.getSolde())
                .dateOuverture(ce.getDateOuverture())
                .clientId(ce.getClient().getId())
                .tauxRemuneration(ce.getTauxRemuneration())
                .build();
        }
    }
}
