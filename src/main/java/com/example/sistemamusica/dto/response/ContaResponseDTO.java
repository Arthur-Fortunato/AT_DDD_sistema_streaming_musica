package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContaResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String numeroCartao;
    private String bandeira;
}