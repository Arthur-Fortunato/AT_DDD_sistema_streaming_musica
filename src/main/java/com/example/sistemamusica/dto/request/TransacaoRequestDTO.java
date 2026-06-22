package com.example.sistemamusica.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransacaoRequestDTO {
    private Long contaId;
    private BigDecimal valor;
    private String plano;
}