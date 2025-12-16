package com.example.projet_raphael_lelievre.adapter.out.persistence;

import com.example.projet_raphael_lelievre.domain.port.out.ConseillerPort;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerPort {

    private final ConseillerRepository conseillerRepository;

    @Override
    public boolean existe(Long id) {
        return conseillerRepository.existsById(id);
    }

    @Override
    public Optional<String> trouverNomParId(Long id) {
        return conseillerRepository.findById(id)
            .map(c -> c.getPrenom() + " " + c.getNom());
    }
}
