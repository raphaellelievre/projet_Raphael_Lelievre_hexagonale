package com.example.projet_raphael_lelievre.domain.port.in;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;

import java.util.List;

public interface ClientUseCase {
    
    ClientDomain creerClient(ClientDomain client);
    
    ClientDomain obtenirClient(Long id);
    
    List<ClientDomain> obtenirTousLesClients();
    
    ClientDomain modifierClient(Long id, ClientDomain client);
    
    void supprimerClient(Long id);
}
