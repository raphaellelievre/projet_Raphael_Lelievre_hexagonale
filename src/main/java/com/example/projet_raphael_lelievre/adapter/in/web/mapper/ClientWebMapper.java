package com.example.projet_raphael_lelievre.adapter.in.web.mapper;

import com.example.projet_raphael_lelievre.domain.model.ClientDomain;
import com.example.projet_raphael_lelievre.domain.port.in.RapportUseCase;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.ClientDTO;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.CompteDTO;
import com.example.projet_raphael_lelievre.adapter.in.web.dto.RapportClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ClientWebMapper {

    private final CompteWebMapper compteMapper;

    public ClientDTO toDTO(ClientDomain domain) {
        return ClientDTO.builder()
            .id(domain.getId())
            .prenom(domain.getPrenom())
            .nom(domain.getNom())
            .adresse(domain.getAdresse())
            .codePostal(domain.getCodePostal())
            .ville(domain.getVille())
            .telephone(domain.getTelephone())
            .conseillerId(domain.getConseillerId())
            .build();
    }

    public ClientDomain toDomain(ClientDTO dto) {
        return ClientDomain.builder()
            .id(dto.getId())
            .prenom(dto.getPrenom())
            .nom(dto.getNom())
            .adresse(dto.getAdresse())
            .codePostal(dto.getCodePostal())
            .ville(dto.getVille())
            .telephone(dto.getTelephone())
            .conseillerId(dto.getConseillerId())
            .build();
    }

    public RapportClientDTO toRapportDTO(RapportUseCase.RapportClient rapport) {
        List<CompteDTO> comptesDTO = rapport.getComptes()
            .stream()
            .map(compteMapper::toDTO)
            .collect(Collectors.toList());

        return RapportClientDTO.builder()
            .clientId(rapport.getClientId())
            .nom(rapport.getNom())
            .prenom(rapport.getPrenom())
            .comptes(comptesDTO)
            .totalSolde(rapport.getTotalSoldes())
            .build();
    }
}
