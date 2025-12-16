package com.example.projet_raphael_lelievre.domain.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDomain {

    private Long id;
    private String prenom;
    private String nom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private Long conseillerId;
    
    @Builder.Default
    private List<CompteDomain> comptes = new ArrayList<>();
}
