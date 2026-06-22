package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssinaturaResponseDTO {
    private Long id;
    private String plano;
    private boolean ativa;
    private Long contaId;
}