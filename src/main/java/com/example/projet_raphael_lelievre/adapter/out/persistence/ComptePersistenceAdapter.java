package com.example.projet_raphael_lelievre.adapter.out.persistence;

import com.example.projet_raphael_lelievre.adapter.out.persistence.mapper.ComptePersistenceMapper;
import com.example.projet_raphael_lelievre.domain.model.CompteDomain;
import com.example.projet_raphael_lelievre.domain.port.out.ComptePort;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ComptePersistenceAdapter implements ComptePort {

    private final CompteRepository compteRepository;
    private final ComptePersistenceMapper mapper;

    @Override
    public CompteDomain sauvegarder(CompteDomain compte) {
        return mapper.toDomain(
            compteRepository.save(mapper.toEntity(compte))
        );
    }

    @Override
    public Optional<CompteDomain> trouverParId(Long id) {
        return compteRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<CompteDomain> trouverParClientId(Long clientId) {
        return compteRepository.findByClientId(clientId)
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public boolean existe(Long id) {
        return compteRepository.existsById(id);
    }
}
