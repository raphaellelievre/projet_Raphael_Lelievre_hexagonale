package com.example.projet_raphael_lelievre.adapter.out.persistence;

import com.example.projet_raphael_lelievre.adapter.out.persistence.mapper.ClientPersistenceMapper;
import com.example.projet_raphael_lelievre.domain.model.ClientDomain;
import com.example.projet_raphael_lelievre.domain.port.out.ClientPort;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPort {

    private final ClientRepository clientRepository;
    private final ClientPersistenceMapper mapper;

    @Override
    public ClientDomain sauvegarder(ClientDomain client) {
        return mapper.toDomain(
            clientRepository.save(mapper.toEntity(client))
        );
    }

    @Override
    public Optional<ClientDomain> trouverParId(Long id) {
        return clientRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<ClientDomain> trouverTous() {
        return clientRepository.findAll()
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void supprimer(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public boolean existe(Long id) {
        return clientRepository.existsById(id);
    }
}
