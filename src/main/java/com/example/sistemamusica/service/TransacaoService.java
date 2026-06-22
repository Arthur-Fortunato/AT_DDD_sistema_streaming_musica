package com.example.sistemamusica.service;

import com.example.sistemamusica.dto.request.TransacaoRequestDTO;
import com.example.sistemamusica.dto.response.TransacaoResponseDTO;
import com.example.sistemamusica.entity.Conta;
import com.example.sistemamusica.entity.Transacao;
import com.example.sistemamusica.repository.ContaRepository;
import com.example.sistemamusica.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransacaoService {
    private final TransacaoRepository transacaoRepository;
    private final ContaRepository contaRepository;

    public TransacaoService(TransacaoRepository transacaoRepository, ContaRepository contaRepository) {
        this.transacaoRepository = transacaoRepository;
        this.contaRepository = contaRepository;
    }

    public TransacaoResponseDTO autorizarTransacao(TransacaoRequestDTO dto) {
        Conta conta = contaRepository.findById(dto.getContaId()).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        Transacao transacao = new Transacao();
        transacao.setConta(conta);
        transacao.setPlano(dto.getPlano());
        transacao.setValor(dto.getValor());
        transacao.setDataHora(LocalDateTime.now());

        if (conta.getNumeroCartao() == null || !conta.isCartaoAtivo()) {
            transacao.setAutorizada(false);
            transacao.setMotivoRecusaTransacao("Cartão inativo ou inexistente");
        } else if (temTransacaoDuplicada(conta.getId(), dto.getValor(), dto.getPlano())) {
            transacao.setAutorizada(false);
            transacao.setMotivoRecusaTransacao("transação duplicada");
        } else if (temAltaFrequencia(conta.getId())) {
            transacao.setAutorizada(false);
            transacao.setMotivoRecusaTransacao("Alta frequência de transações");
        } else {
            transacao.setAutorizada(true);
            transacao.setMotivoRecusaTransacao(null);
        }

        Transacao transacaoSalva = transacaoRepository.save(transacao);
        return new TransacaoResponseDTO(transacaoSalva.getId(), transacaoSalva.getValor(), transacaoSalva.getDataHora(), transacaoSalva.isAutorizada(), transacaoSalva.getMotivoRecusaTransacao(), conta.getId());
    }

    private boolean temAltaFrequencia(Long contaId) {
        List<Transacao> transacoes = transacaoRepository.findByContaId(contaId);
        LocalDateTime doisMinutosAtras = LocalDateTime.now().minusMinutes(2);
        long quantidadeRecentes = transacoes.stream().filter(transacao -> transacao.getDataHora().isAfter(doisMinutosAtras)).count();
        return quantidadeRecentes >= 3;
    }

    private boolean temTransacaoDuplicada(Long contaId, BigDecimal valor, String plano) {
        List<Transacao> transacoes = transacaoRepository.findByContaId(contaId);
        LocalDateTime doisMinutosAtras = LocalDateTime.now().minusMinutes(2);
        long quantidadeSemelhantes = transacoes.stream()
                .filter(transacao -> transacao.getDataHora().isAfter(doisMinutosAtras))
                .filter(transacao -> transacao.getValor().compareTo(valor) == 0)
                .filter(transacao -> transacao.getPlano() != null)
                .filter(transacao -> transacao.getPlano().equalsIgnoreCase(plano)).count();
        return quantidadeSemelhantes >= 2;
    }
}