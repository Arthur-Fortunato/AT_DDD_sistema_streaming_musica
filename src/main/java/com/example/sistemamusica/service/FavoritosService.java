package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.request.FavoritosRequestDTO;
import com.example.sistemamusica.dto.response.FavoritosResponseDTO;
import com.example.sistemamusica.dto.response.MusicaResponseDTO;
import com.example.sistemamusica.entity.Conta;
import com.example.sistemamusica.entity.Favoritos;
import com.example.sistemamusica.entity.Musica;
import com.example.sistemamusica.repository.ContaRepository;
import com.example.sistemamusica.repository.FavoritosRepository;
import com.example.sistemamusica.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoritosService {
    private final ContaRepository contaRepository;
    private final MusicaRepository musicaRepository;
    private final FavoritosRepository favoritosRepository;

    public FavoritosService(ContaRepository contaRepository, MusicaRepository musicaRepository, FavoritosRepository favoritosRepository) {
        this.contaRepository = contaRepository;
        this.musicaRepository = musicaRepository;
        this.favoritosRepository = favoritosRepository;
    }

    public FavoritosResponseDTO adicionarFavoritos(FavoritosRequestDTO dto) {
        Conta conta = contaRepository.findById(dto.getContaId()).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        Favoritos favoritos = conta.getFavoritos();
        List<Musica> musicas = musicaRepository.findAllById(dto.getMusicasIds());
        favoritos.getMusicas().addAll(musicas);
        Favoritos favoritosSalvo = favoritosRepository.save(favoritos);
        List<MusicaResponseDTO> musicasDTO = favoritosSalvo.getMusicas().stream()
                .map(m -> new MusicaResponseDTO(m.getId(), m.getNome(), m.getArtista())).toList();
        return new FavoritosResponseDTO(favoritosSalvo.getId(), conta.getId(), musicasDTO);
    }
}