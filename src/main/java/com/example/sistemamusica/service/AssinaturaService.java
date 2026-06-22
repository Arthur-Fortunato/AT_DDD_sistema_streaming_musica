package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.request.AssinaturaRequestDTO;
import com.example.sistemamusica.dto.response.AssinaturaResponseDTO;
import com.example.sistemamusica.entity.Assinatura;
import com.example.sistemamusica.entity.Conta;
import com.example.sistemamusica.repository.AssinaturaRepository;
import com.example.sistemamusica.repository.ContaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AssinaturaService {
    private final ContaRepository contaRepository;
    private final AssinaturaRepository assinaturaRepository;

    public AssinaturaService(ContaRepository contaRepository, AssinaturaRepository assinaturaRepository) {
        this.contaRepository = contaRepository;
        this.assinaturaRepository = assinaturaRepository;
    }

    public AssinaturaResponseDTO contratarPlano(AssinaturaRequestDTO dto) {
        Conta conta = contaRepository.findById(dto.getContaId()).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        if (conta.getAssinatura() != null && conta.getAssinatura().isAtiva()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuário já possui uma assinatura ativa");
        }

        Assinatura assinatura = new Assinatura();
        assinatura.setPlano(dto.getPlano());
        assinatura.setAtiva(true);
        Assinatura assinaturaSalva = assinaturaRepository.save(assinatura);
        conta.setAssinatura(assinaturaSalva);
        contaRepository.save(conta);
        return new AssinaturaResponseDTO(assinaturaSalva.getId(), assinaturaSalva.getPlano(), assinaturaSalva.isAtiva(), conta.getId());
    }
}