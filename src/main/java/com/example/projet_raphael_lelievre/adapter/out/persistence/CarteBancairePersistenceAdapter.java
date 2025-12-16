package com.example.projet_raphael_lelievre.adapter.out.persistence;

import com.example.projet_raphael_lelievre.adapter.out.persistence.mapper.CarteBancairePersistenceMapper;
import com.example.projet_raphael_lelievre.domain.model.CarteBancaireDomain;
import com.example.projet_raphael_lelievre.domain.port.out.CarteBancairePort;
import com.example.projet_raphael_lelievre.adapter.out.persistence.repository.CarteBancaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CarteBancairePersistenceAdapter implements CarteBancairePort {

    private final CarteBancaireRepository carteBancaireRepository;
    private final CarteBancairePersistenceMapper mapper;

    @Override
    public CarteBancaireDomain sauvegarder(CarteBancaireDomain carte) {
        return mapper.toDomain(
            carteBancaireRepository.save(mapper.toEntity(carte))
        );
    }

    @Override
    public Optional<CarteBancaireDomain> trouverParId(Long id) {
        return carteBancaireRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<CarteBancaireDomain> trouverParClientId(Long clientId) {
        return carteBancaireRepository.findByCompte_Client_Id(clientId)
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void desactiverCartesParClientId(Long clientId) {
        carteBancaireRepository.findByCompte_Client_Id(clientId)
            .forEach(carte -> {
                carte.setActive(false);
                carteBancaireRepository.save(carte);
            });
    }
}
