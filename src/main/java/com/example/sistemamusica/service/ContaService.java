package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.request.ContaRequestDTO;
import com.example.sistemamusica.dto.response.ContaResponseDTO;
import com.example.sistemamusica.entity.Conta;
import com.example.sistemamusica.entity.Favoritos;
import com.example.sistemamusica.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContaService {
    private final ContaRepository contaRepository;

    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public ContaResponseDTO criarConta(ContaRequestDTO dto) {
        Conta conta = new Conta();
        conta.setNome(dto.getNome());
        conta.setEmail(dto.getEmail());
        conta.setNumeroCartao(dto.getNumeroCartao());
        conta.setBandeira(dto.getBandeira());
        conta.setCartaoAtivo(true);
        conta.setFavoritos(new Favoritos());
        Conta contaSalva = contaRepository.save(conta);
        return new ContaResponseDTO(contaSalva.getId(), contaSalva.getNome(), contaSalva.getEmail(), contaSalva.getNumeroCartao(), contaSalva.getBandeira());
    }

    public List<ContaResponseDTO> listarContas() {
        return contaRepository.findAll().stream().map(conta -> new ContaResponseDTO(conta.getId(), conta.getNome(), conta.getEmail(), conta.getNumeroCartao(), conta.getBandeira())).toList();
    }
}