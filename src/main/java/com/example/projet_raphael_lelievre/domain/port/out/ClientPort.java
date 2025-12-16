package com.example.projet_raphael_lelievre.domain.port.out;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;

import java.util.List;
import java.util.Optional;

public interface ClientPort {
    
    ClientDomain sauvegarder(ClientDomain client);
    
    Optional<ClientDomain> trouverParId(Long id);
    
    List<ClientDomain> trouverTous();
    
    void supprimer(Long id);
    
    boolean existe(Long id);
}
