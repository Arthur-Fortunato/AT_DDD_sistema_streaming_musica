package com.example.sistemamusica.repository;

import com.example.sistemamusica.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
}