package com.fatec.GerenciamentoPropriedades.service;

import com.fatec.GerenciamentoPropriedades.model.*;
import com.fatec.GerenciamentoPropriedades.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransacaoService {
    
    @Autowired
    private TransacaoRepository transacaoRepository;
    
    public List<Transacao> listarPorPessoa(Long pessoaId) {
        return transacaoRepository.findByPessoaId(pessoaId);
    }
    
    public List<Transacao> listarPorTipo(TipoTransacao tipo) {
        return transacaoRepository.findByTipo(tipo);
    }
    
    public List<Transacao> listarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return transacaoRepository.findByDataTransacaoBetween(inicio, fim);
    }
    
    @Transactional
    public Transacao registrarTransacao(Pessoa pessoa, TipoTransacao tipo, BigDecimal valor, String descricao) {
        Transacao transacao = new Transacao(pessoa, tipo, valor, descricao);
        return transacaoRepository.save(transacao);
    }
    
    @Transactional
    public Transacao registrarCompraAcoes(Pessoa pessoa, Ativo ativo, Integer quantidade, BigDecimal valorTotal) {
        Transacao transacao = new Transacao(pessoa, TipoTransacao.COMPRA_ACOES, valorTotal, 
            "Compra de " + quantidade + " ações de " + ativo.getNome());
        transacao.setAtivo(ativo);
        transacao.setQuantidadeAcoes(quantidade);
        return transacaoRepository.save(transacao);
    }
    
    @Transactional
    public Transacao registrarVendaAcoes(Pessoa pessoa, Ativo ativo, Integer quantidade, BigDecimal valorTotal) {
        Transacao transacao = new Transacao(pessoa, TipoTransacao.VENDA_ACOES, valorTotal, 
            "Venda de " + quantidade + " ações de " + ativo.getNome());
        transacao.setAtivo(ativo);
        transacao.setQuantidadeAcoes(quantidade);
        return transacaoRepository.save(transacao);
    }
    
    public BigDecimal calcularTotalTransacoesPorTipo(Long pessoaId, TipoTransacao tipo) {
        List<Transacao> transacoes = transacaoRepository.findByPessoaIdAndTipo(pessoaId, tipo);
        return transacoes.stream()
            .map(Transacao::getValor)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public List<Transacao> buscarExtratoPorPessoa(Long pessoaId, LocalDateTime inicio, LocalDateTime fim) {
        return transacaoRepository.findByPessoaIdAndDataTransacaoBetweenOrderByDataTransacaoDesc(pessoaId, inicio, fim);
    }
}
