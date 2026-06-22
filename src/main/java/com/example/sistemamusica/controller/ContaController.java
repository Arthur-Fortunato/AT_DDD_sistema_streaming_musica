package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.request.ContaRequestDTO;
import com.example.sistemamusica.dto.response.ContaResponseDTO;
import com.example.sistemamusica.service.ContaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contas")
public class ContaController {
    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @PostMapping
    public ContaResponseDTO criarConta(@RequestBody ContaRequestDTO dto) {
        return contaService.criarConta(dto);
    }

    @GetMapping
    public List<ContaResponseDTO> listarContas() {
        return contaService.listarContas();
    }
}