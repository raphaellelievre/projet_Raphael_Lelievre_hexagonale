package com.example.projet_raphael_lelievre.domain.port.in;

import com.example.projet_raphael_lelievre.domain.model.CompteDomain;

import java.util.List;

public interface RapportUseCase {
    
    RapportClient genererRapportClient(Long clientId);
    
    class RapportClient {
        private Long clientId;
        private String nom;
        private String prenom;
        private List<CompteDomain> comptes;
        private Double totalSoldes;
        
        public RapportClient(Long clientId, String nom, String prenom, 
                            List<CompteDomain> comptes, Double totalSoldes) {
            this.clientId = clientId;
            this.nom = nom;
            this.prenom = prenom;
            this.comptes = comptes;
            this.totalSoldes = totalSoldes;
        }
        
        public Long getClientId() { return clientId; }
        public String getNom() { return nom; }
        public String getPrenom() { return prenom; }
        public List<CompteDomain> getComptes() { return comptes; }
        public Double getTotalSoldes() { return totalSoldes; }
    }
}
