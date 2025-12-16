package com.example.projet_raphael_lelievre.domain.port.in;

import com.example.projet_raphael_lelievre.domain.model.CarteBancaireDomain;

public interface CarteBancaireUseCase {
    
    void desactiverCartesParClient(Long clientId);
    
    CarteBancaireDomain obtenirCarte(Long id);
}
