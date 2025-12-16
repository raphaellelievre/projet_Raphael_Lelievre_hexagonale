package com.example.projet_raphael_lelievre.adapter.in.web;

import com.example.projet_raphael_lelievre.adapter.in.web.mapper.ClientWebMapper;
import com.example.projet_raphael_lelievre.domain.port.in.ClientUseCase;
import com.example.projet_raphael_lelievre.domain.port.in.RapportUseCase;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.ClientDTO;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.RapportClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientUseCase clientUseCase;
    private final RapportUseCase rapportUseCase;
    private final ClientWebMapper clientMapper;

    @PostMapping
    public ClientDTO createClient(@RequestBody ClientDTO dto) {
        return clientMapper.toDTO(
            clientUseCase.creerClient(clientMapper.toDomain(dto))
        );
    }

    @GetMapping("/{id}")
    public ClientDTO getClient(@PathVariable Long id) {
        return clientMapper.toDTO(clientUseCase.obtenirClient(id));
    }

    @GetMapping
    public List<ClientDTO> getAllClients() {
        return clientUseCase.obtenirTousLesClients()
            .stream()
            .map(clientMapper::toDTO)
            .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ClientDTO updateClient(@PathVariable Long id, @RequestBody ClientDTO dto) {
        return clientMapper.toDTO(
            clientUseCase.modifierClient(id, clientMapper.toDomain(dto))
        );
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientUseCase.supprimerClient(id);
    }

    @GetMapping("/{id}/rapport")
    public RapportClientDTO rapport(@PathVariable Long id) {
        return clientMapper.toRapportDTO(rapportUseCase.genererRapportClient(id));
    }
}
