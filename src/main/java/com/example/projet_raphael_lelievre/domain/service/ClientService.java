package com.example.projet_raphael_lelievre.domain.service;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;
import com.example.projet_raphael_lelievre.domain.port.in.CarteBancaireUseCase;
import com.example.projet_raphael_lelievre.domain.port.in.ClientUseCase;
import com.example.projet_raphael_lelievre.domain.port.out.ClientPort;
import com.example.projet_raphael_lelievre.domain.port.out.ConseillerPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ClientService implements ClientUseCase {

    private final ClientPort clientPort;
    private final ConseillerPort conseillerPort;
    private final CarteBancaireUseCase carteBancaireUseCase;

    @Override
    public ClientDomain creerClient(ClientDomain client) {
        if (!conseillerPort.existe(client.getConseillerId())) {
            throw new IllegalArgumentException("Conseiller introuvable avec l'id: " + client.getConseillerId());
        }
        return clientPort.sauvegarder(client);
    }

    @Override
    public ClientDomain obtenirClient(Long id) {
        return clientPort.trouverParId(id)
            .orElseThrow(() -> new IllegalArgumentException("Client introuvable avec l'id: " + id));
    }

    @Override
    public List<ClientDomain> obtenirTousLesClients() {
        return clientPort.trouverTous();
    }

    @Override
    public ClientDomain modifierClient(Long id, ClientDomain client) {
        ClientDomain existant = clientPort.trouverParId(id)
            .orElseThrow(() -> new IllegalArgumentException("Client introuvable avec l'id: " + id));
        
        existant.setPrenom(client.getPrenom());
        existant.setNom(client.getNom());
        existant.setAdresse(client.getAdresse());
        existant.setCodePostal(client.getCodePostal());
        existant.setVille(client.getVille());
        existant.setTelephone(client.getTelephone());
        
        return clientPort.sauvegarder(existant);
    }

    @Override
    public void supprimerClient(Long id) {
        if (!clientPort.existe(id)) {
            throw new IllegalArgumentException("Client introuvable avec l'id: " + id);
        }
        carteBancaireUseCase.desactiverCartesParClient(id);
        clientPort.supprimer(id);
    }
}
