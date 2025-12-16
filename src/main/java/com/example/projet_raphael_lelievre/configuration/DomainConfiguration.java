package com.example.projet_raphael_lelievre.configuration;

import com.example.projet_raphael_lelievre.domain.port.in.CarteBancaireUseCase;
import com.example.projet_raphael_lelievre.domain.port.in.ClientUseCase;
import com.example.projet_raphael_lelievre.domain.port.in.CompteUseCase;
import com.example.projet_raphael_lelievre.domain.port.in.RapportUseCase;
import com.example.projet_raphael_lelievre.domain.port.out.CarteBancairePort;
import com.example.projet_raphael_lelievre.domain.port.out.ClientPort;
import com.example.projet_raphael_lelievre.domain.port.out.ComptePort;
import com.example.projet_raphael_lelievre.domain.port.out.ConseillerPort;
import com.example.projet_raphael_lelievre.domain.service.CarteBancaireService;
import com.example.projet_raphael_lelievre.domain.service.ClientService;
import com.example.projet_raphael_lelievre.domain.service.CompteService;
import com.example.projet_raphael_lelievre.domain.service.RapportService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration Spring pour les beans du domaine.
 * Cette classe permet de garder le domaine pur (sans annotations Spring)
 * tout en déclarant les services comme des beans Spring.
 */
@Configuration
public class DomainConfiguration {

    @Bean
    public ClientUseCase clientUseCase(
            ClientPort clientPort,
            ConseillerPort conseillerPort,
            CarteBancaireUseCase carteBancaireUseCase) {
        return new ClientService(clientPort, conseillerPort, carteBancaireUseCase);
    }

    @Bean
    public CompteUseCase compteUseCase(ComptePort comptePort) {
        return new CompteService(comptePort);
    }

    @Bean
    public RapportUseCase rapportUseCase(ClientPort clientPort, ComptePort comptePort) {
        return new RapportService(clientPort, comptePort);
    }

    @Bean
    public CarteBancaireUseCase carteBancaireUseCase(CarteBancairePort carteBancairePort) {
        return new CarteBancaireService(carteBancairePort);
    }
}
