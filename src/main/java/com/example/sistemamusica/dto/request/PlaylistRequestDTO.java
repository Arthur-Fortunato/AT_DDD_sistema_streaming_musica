package com.example.sistemamusica.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class PlaylistRequestDTO {
    private String nome;
    private Long contaId;
    private List<Long> musicasIds;
}