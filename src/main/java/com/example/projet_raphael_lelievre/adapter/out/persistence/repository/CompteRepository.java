package com.example.projet_raphael_lelievre.adapter.out.persistence.repository;

import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    List<Compte> findByClientId(Long clientId);
}