package com.example.projet_raphael_lelievre.domain.service;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;
import com.example.projet_raphael_lelievre.domain.model.CompteDomain;
import com.example.projet_raphael_lelievre.domain.port.in.RapportUseCase;
import com.example.projet_raphael_lelievre.domain.port.out.ClientPort;
import com.example.projet_raphael_lelievre.domain.port.out.ComptePort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class RapportService implements RapportUseCase {

    private final ClientPort clientPort;
    private final ComptePort comptePort;

    @Override
    public RapportClient genererRapportClient(Long clientId) {
        ClientDomain client = clientPort.trouverParId(clientId)
            .orElseThrow(() -> new IllegalArgumentException("Client introuvable avec l'id: " + clientId));
        
        List<CompteDomain> comptes = comptePort.trouverParClientId(clientId);
        Double totalSoldes = comptes.stream()
            .mapToDouble(CompteDomain::getSolde)
            .sum();
        
        return new RapportClient(
            client.getId(),
            client.getNom(),
            client.getPrenom(),
            comptes,
            totalSoldes
        );
    }
}
