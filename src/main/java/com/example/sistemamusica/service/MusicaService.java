package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.response.MusicaResponseDTO;
import com.example.sistemamusica.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicaService {
    private final MusicaRepository musicaRepository;

    public MusicaService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }

    public List<MusicaResponseDTO> listarMusicas() {
        return musicaRepository.findAll().stream()
                .map(musica -> new MusicaResponseDTO(musica.getId(), musica.getNome(), musica.getArtista())).toList();
    }
}