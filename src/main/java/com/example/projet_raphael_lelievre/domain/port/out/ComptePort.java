package com.example.projet_raphael_lelievre.domain.port.out;

import com.example.projet_raphael_lelievre.domain.model.CompteDomain;

import java.util.List;
import java.util.Optional;

public interface ComptePort {
    
    CompteDomain sauvegarder(CompteDomain compte);
    
    Optional<CompteDomain> trouverParId(Long id);
    
    List<CompteDomain> trouverParClientId(Long clientId);
    
    boolean existe(Long id);
}
