package com.example.sistemamusica.repository;

import com.example.sistemamusica.entity.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
}