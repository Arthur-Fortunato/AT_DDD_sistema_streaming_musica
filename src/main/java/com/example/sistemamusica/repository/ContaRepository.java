package com.example.sistemamusica.repository;

import com.example.sistemamusica.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}