package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.request.PlaylistRequestDTO;
import com.example.sistemamusica.dto.response.MusicaResponseDTO;
import com.example.sistemamusica.dto.response.PlaylistResponseDTO;
import com.example.sistemamusica.entity.Conta;
import com.example.sistemamusica.entity.Musica;
import com.example.sistemamusica.entity.Playlist;
import com.example.sistemamusica.repository.ContaRepository;
import com.example.sistemamusica.repository.MusicaRepository;
import com.example.sistemamusica.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final ContaRepository contaRepository;
    private final MusicaRepository musicaRepository;

    public PlaylistService(PlaylistRepository playlistRepository, ContaRepository contaRepository, MusicaRepository musicaRepository) {
        this.playlistRepository = playlistRepository;
        this.contaRepository = contaRepository;
        this.musicaRepository = musicaRepository;
    }

    public PlaylistResponseDTO criarPlaylist(PlaylistRequestDTO dto) {
        Conta conta = contaRepository.findById(dto.getContaId()).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        List<Musica> musicas = musicaRepository.findAllById(dto.getMusicasIds());
        Playlist playlist = new Playlist();
        playlist.setNome(dto.getNome());
        playlist.setConta(conta);
        playlist.setMusicas(musicas);
        Playlist playlistSalva = playlistRepository.save(playlist);
        List<MusicaResponseDTO> musicasDTO = playlistSalva.getMusicas().stream()
                .map(musica -> new MusicaResponseDTO(musica.getId(), musica.getNome(), musica.getArtista())).toList();
        return new PlaylistResponseDTO(playlistSalva.getId(), playlistSalva.getNome(), playlistSalva.getConta().getId(), musicasDTO);
    }

    public List<PlaylistResponseDTO> listarPlaylists() {
        return playlistRepository.findAll().stream()
                .map(playlist -> {
                    List<MusicaResponseDTO> musicasDTO = playlist.getMusicas().stream()
                            .map(musica -> new MusicaResponseDTO(musica.getId(), musica.getNome(), musica.getArtista())).toList();
                    return new PlaylistResponseDTO(playlist.getId(), playlist.getNome(), playlist.getConta().getId(), musicasDTO);
                }).toList();
    }
}