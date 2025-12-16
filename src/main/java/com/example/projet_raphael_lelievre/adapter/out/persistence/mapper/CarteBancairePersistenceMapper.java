package com.example.projet_raphael_lelievre.adapter.out.persistence.mapper;

import com.example.projet_raphael_lelievre.domain.model.CarteBancaireDomain;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.CarteBancaire;
import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Compte;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CarteBancairePersistenceMapper {

    private final CompteRepository compteRepository;

    public CarteBancaire toEntity(CarteBancaireDomain domain) {
        Compte compte = null;
        if (domain.getCompteId() != null) {
            compte = compteRepository.findById(domain.getCompteId())
                .orElseThrow(() -> new IllegalArgumentException("Compte introuvable"));
        }

        return CarteBancaire.builder()
            .id(domain.getId())
            .active(domain.getActive())
            .compte(compte)
            .build();
    }

    public CarteBancaireDomain toDomain(CarteBancaire entity) {
        return CarteBancaireDomain.builder()
            .id(entity.getId())
            .active(entity.isActive())
            .compteId(entity.getCompte() != null ? entity.getCompte().getId() : null)
            .build();
    }
}
