package com.example.projet_raphael_lelievre.adapter.out.persistence.mapper;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Client;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Conseiller;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientPersistenceMapper {

    private final ConseillerRepository conseillerRepository;

    public Client toEntity(ClientDomain domain) {
        Conseiller conseiller = conseillerRepository.findById(domain.getConseillerId())
            .orElseThrow(() -> new IllegalArgumentException("Conseiller introuvable"));

        Client client = new Client();
        client.setId(domain.getId());
        client.setPrenom(domain.getPrenom());
        client.setNom(domain.getNom());
        client.setAdresse(domain.getAdresse());
        client.setCodePostal(domain.getCodePostal());
        client.setVille(domain.getVille());
        client.setTelephone(domain.getTelephone());
        client.setConseiller(conseiller);
        return client;
    }

    public ClientDomain toDomain(Client entity) {
        return ClientDomain.builder()
            .id(entity.getId())
            .prenom(entity.getPrenom())
            .nom(entity.getNom())
            .adresse(entity.getAdresse())
            .codePostal(entity.getCodePostal())
            .ville(entity.getVille())
            .telephone(entity.getTelephone())
            .conseillerId(entity.getConseiller().getId())
            .build();
    }
}
