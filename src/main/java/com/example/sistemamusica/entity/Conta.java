package com.example.sistemamusica.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String numeroCartao;
    private String bandeira;
    private boolean cartaoAtivo;
    @OneToOne(cascade = CascadeType.ALL)
    private Assinatura assinatura;
    @OneToOne(cascade = CascadeType.ALL)
    private Favoritos favoritos;
    @OneToMany(mappedBy = "conta", cascade = CascadeType.ALL)
    private List<Playlist> playlists = new ArrayList<>();
}
