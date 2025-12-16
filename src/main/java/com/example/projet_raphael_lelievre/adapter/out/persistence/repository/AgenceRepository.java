package com.example.projet_raphael_lelievre.adapter.out.persistence.repository;

import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenceRepository extends JpaRepository<Agence, String> {
}