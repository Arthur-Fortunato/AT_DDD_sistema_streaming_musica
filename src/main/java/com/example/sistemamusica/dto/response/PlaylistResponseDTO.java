package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PlaylistResponseDTO {
    private Long id;
    private String nome;
    private Long contaId;
    private List<MusicaResponseDTO> musicas;
}