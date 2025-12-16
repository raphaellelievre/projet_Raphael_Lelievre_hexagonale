package com.example.projet_raphael_lelievre.domain.service;

import com.example.projet_raphael_lelievre.domain.model.CompteDomain;
import com.example.projet_raphael_lelievre.domain.port.in.CompteUseCase;
import com.example.projet_raphael_lelievre.domain.port.out.ComptePort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CompteService implements CompteUseCase {

    private final ComptePort comptePort;

    @Override
    public CompteDomain obtenirCompte(Long id) {
        return comptePort.trouverParId(id)
            .orElseThrow(() -> new IllegalArgumentException("Compte introuvable avec l'id: " + id));
    }

    @Override
    public List<CompteDomain> obtenirComptesParClient(Long clientId) {
        return comptePort.trouverParClientId(clientId);
    }

    @Override
    public CompteDomain crediter(Long compteId, Double montant) {
        CompteDomain compte = obtenirCompte(compteId);
        compte.crediter(montant);
        return comptePort.sauvegarder(compte);
    }

    @Override
    public CompteDomain debiter(Long compteId, Double montant) {
        CompteDomain compte = obtenirCompte(compteId);
        compte.debiter(montant);
        return comptePort.sauvegarder(compte);
    }

    @Override
    public void effectuerVirement(Long sourceId, Long destinationId, Double montant) {
        if (sourceId.equals(destinationId)) {
            throw new IllegalArgumentException("Les comptes source et destination doivent être différents");
        }
        if (montant == null || montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        
        debiter(sourceId, montant);
        crediter(destinationId, montant);
    }
}
