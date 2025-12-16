package com.example.projet_raphael_lelievre.adapter.in.web;

import com.example.projet_raphael_lelievre.domain.port.in.CompteUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service wrapper qui ajoute la gestion transactionnelle aux use cases du domaine.
 * Permet de garder le domaine pur tout en gérant les transactions au niveau de l'adaptateur.
 */
@Service
@RequiredArgsConstructor
public class TransactionalCompteService {

    private final CompteUseCase compteUseCase;

    @Transactional
    public void effectuerVirementTransactionnel(Long sourceId, Long destinationId, Double montant) {
        compteUseCase.effectuerVirement(sourceId, destinationId, montant);
    }
}
