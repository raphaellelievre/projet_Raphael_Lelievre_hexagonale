package com.example.projet_raphael_lelievre.domain.port.out;

import com.example.projet_raphael_lelievre.domain.model.CarteBancaireDomain;

import java.util.List;
import java.util.Optional;

public interface CarteBancairePort {
    
    CarteBancaireDomain sauvegarder(CarteBancaireDomain carte);
    
    Optional<CarteBancaireDomain> trouverParId(Long id);
    
    List<CarteBancaireDomain> trouverParClientId(Long clientId);
    
    void desactiverCartesParClientId(Long clientId);
}
