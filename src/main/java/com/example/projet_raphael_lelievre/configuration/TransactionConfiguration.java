package com.example.projet_raphael_lelievre.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Configuration pour la gestion des transactions.
 * Le TransactionTemplate permet de gérer les transactions de façon programmatique
 * sans annotations dans le domaine.
 */
@Configuration
public class TransactionConfiguration {

    @Bean
    public TransactionTemplate transactionTemplate(PlatformTransactionManager transactionManager) {
        return new TransactionTemplate(transactionManager);
    }
}
