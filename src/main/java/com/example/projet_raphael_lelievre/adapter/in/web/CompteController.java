package com.example.projet_raphael_lelievre.adapter.in.web;

import com.example.projet_raphael_lelievre.adapter.in.web.mapper.CompteWebMapper;
import com.example.projet_raphael_lelievre.domain.port.in.CompteUseCase;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.CompteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteUseCase compteUseCase;
    private final CompteWebMapper compteMapper;
    private final TransactionalCompteService transactionalCompteService;

    @GetMapping("/{id}")
    public CompteDTO getCompte(@PathVariable Long id) {
        return compteMapper.toDTO(compteUseCase.obtenirCompte(id));
    }

    @GetMapping("/client/{clientId}")
    public List<CompteDTO> getComptesByClient(@PathVariable Long clientId) {
        return compteUseCase.obtenirComptesParClient(clientId)
            .stream()
            .map(compteMapper::toDTO)
            .collect(Collectors.toList());
    }

    @PostMapping("/{id}/credit")
    public CompteDTO credit(@PathVariable Long id, @RequestParam Double montant) {
        return compteMapper.toDTO(compteUseCase.crediter(id, montant));
    }

    @PostMapping("/{id}/debit")
    public CompteDTO debit(@PathVariable Long id, @RequestParam Double montant) {
        return compteMapper.toDTO(compteUseCase.debiter(id, montant));
    }

    @PostMapping("/virement")
    public String virement(
            @RequestParam Long sourceId,
            @RequestParam Long destinationId,
            @RequestParam Double montant) {

        transactionalCompteService.effectuerVirementTransactionnel(sourceId, destinationId, montant);
        return "Virement effectué avec succès";
    }
}
