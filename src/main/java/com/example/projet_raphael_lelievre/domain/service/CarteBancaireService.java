package com.example.projet_raphael_lelievre.domain.service;

import com.example.projet_raphael_lelievre.domain.model.CarteBancaireDomain;
import com.example.projet_raphael_lelievre.domain.port.in.CarteBancaireUseCase;
import com.example.projet_raphael_lelievre.domain.port.out.CarteBancairePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CarteBancaireService implements CarteBancaireUseCase {

    private final CarteBancairePort carteBancairePort;

    @Override
    public void desactiverCartesParClient(Long clientId) {
        carteBancairePort.desactiverCartesParClientId(clientId);
    }

    @Override
    public CarteBancaireDomain obtenirCarte(Long id) {
        return carteBancairePort.trouverParId(id)
            .orElseThrow(() -> new IllegalArgumentException("Carte bancaire introuvable avec l'id: " + id));
    }
}
