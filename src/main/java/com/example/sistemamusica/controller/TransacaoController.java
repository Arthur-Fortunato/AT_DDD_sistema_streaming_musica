package com.example.sistemamusica.controller;

import com.example.sistemamusica.dto.request.TransacaoRequestDTO;
import com.example.sistemamusica.dto.response.TransacaoResponseDTO;
import com.example.sistemamusica.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {
    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public TransacaoResponseDTO autorizarTransacao(@RequestBody TransacaoRequestDTO dto) {
        return transacaoService.autorizarTransacao(dto);
    }
}