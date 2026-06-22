package com.example.sistemamusica.repository;

import com.example.sistemamusica.entity.Favoritos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoritosRepository extends JpaRepository<Favoritos, Long> {
}