package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.response.MusicaResponseDTO;
import com.example.sistemamusica.service.MusicaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
public class MusicaController {
    private final MusicaService musicaService;

    public MusicaController(MusicaService musicaService) {
        this.musicaService = musicaService;
    }

    @GetMapping
    public List<MusicaResponseDTO> listarMusicas() {
        return musicaService.listarMusicas();
    }
}