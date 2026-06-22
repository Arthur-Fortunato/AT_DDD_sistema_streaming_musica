package com.example.sistemamusica.dto.request;

import lombok.Data;

@Data
public class ContaRequestDTO {
    private String nome;
    private String email;
    private String numeroCartao;
    private String bandeira;
}