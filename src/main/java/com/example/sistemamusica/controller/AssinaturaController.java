package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.request.AssinaturaRequestDTO;
import com.example.sistemamusica.dto.response.AssinaturaResponseDTO;
import com.example.sistemamusica.service.AssinaturaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assinaturas")
public class AssinaturaController {
    private final AssinaturaService assinaturaService;

    public AssinaturaController(AssinaturaService assinaturaService) {
        this.assinaturaService = assinaturaService;
    }

    @PostMapping
    public AssinaturaResponseDTO contratarPlano(@RequestBody AssinaturaRequestDTO dto) {
        return assinaturaService.contratarPlano(dto);
    }
}