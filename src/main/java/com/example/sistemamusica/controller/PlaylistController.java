package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.request.PlaylistRequestDTO;
import com.example.sistemamusica.dto.response.PlaylistResponseDTO;
import com.example.sistemamusica.service.PlaylistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {
    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping
    public PlaylistResponseDTO criarPlaylist(@RequestBody PlaylistRequestDTO dto) {
        return playlistService.criarPlaylist(dto);
    }

    @GetMapping
    public List<PlaylistResponseDTO> listarPlaylists() {
        return playlistService.listarPlaylists();
    }
}