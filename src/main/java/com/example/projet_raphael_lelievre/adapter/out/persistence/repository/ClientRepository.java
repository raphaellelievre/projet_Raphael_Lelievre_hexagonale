package com.example.projet_raphael_lelievre.adapter.out.persistence.repository;

import com.example.projet_raphael_lelievre.adapter.out.persistence.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}