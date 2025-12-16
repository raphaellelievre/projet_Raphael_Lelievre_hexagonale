package com.example.projet_raphael_lelievre.domain.port.out;

import java.util.Optional;

public interface ConseillerPort {
    
    boolean existe(Long id);
    
    Optional<String> trouverNomParId(Long id);
}
