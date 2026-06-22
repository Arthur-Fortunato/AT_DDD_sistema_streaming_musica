package com.example.sistemamusica.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FavoritosResponseDTO {
    private Long id;
    private Long contaId;
    private List<MusicaResponseDTO> musicas;
}