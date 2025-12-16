package com.example.projet_raphael_lelievre.domain.port.in;

import com.example.projet_raphael_lelievre.domain.model.CompteDomain;

import java.util.List;

public interface CompteUseCase {
    
    CompteDomain obtenirCompte(Long id);
    
    List<CompteDomain> obtenirComptesParClient(Long clientId);
    
    CompteDomain crediter(Long compteId, Double montant);
    
    CompteDomain debiter(Long compteId, Double montant);
    
    void effectuerVirement(Long sourceId, Long destinationId, Double montant);
}
