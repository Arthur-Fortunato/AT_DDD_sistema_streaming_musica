package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransacaoResponseDTO {
    private Long id;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private boolean autorizada;
    private String motivoRecusa;
    private Long contaId;
}