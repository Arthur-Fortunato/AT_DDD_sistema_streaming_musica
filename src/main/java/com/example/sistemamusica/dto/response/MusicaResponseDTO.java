package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MusicaResponseDTO {
    private Long id;
    private String nome;
    private String artista;
}