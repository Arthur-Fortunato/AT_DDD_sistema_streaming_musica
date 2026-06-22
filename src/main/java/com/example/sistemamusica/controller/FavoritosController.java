package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.request.FavoritosRequestDTO;
import com.example.sistemamusica.dto.response.FavoritosResponseDTO;
import com.example.sistemamusica.service.FavoritosService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favoritos")
public class FavoritosController {
    private final FavoritosService favoritosService;

    public FavoritosController(FavoritosService favoritosService) {
        this.favoritosService = favoritosService;
    }

    @PostMapping
    public FavoritosResponseDTO adicionarFavoritos(@RequestBody FavoritosRequestDTO dto) {
        return favoritosService.adicionarFavoritos(dto);
    }
}