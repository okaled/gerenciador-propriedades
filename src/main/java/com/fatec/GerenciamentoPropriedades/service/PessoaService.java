package com.fatec.GerenciamentoPropriedades.service;

import com.fatec.GerenciamentoPropriedades.model.*;
import com.fatec.GerenciamentoPropriedades.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {
    
    @Autowired
    private PessoaRepository pessoaRepository;
    
    @Autowired
    private TransacaoService transacaoService;
    
    public List<Pessoa> listarTodas() {
        return pessoaRepository.findAll();
    }
    
    public Optional<Pessoa> buscarPorId(Long id) {
        return pessoaRepository.findById(id);
    }
    
    @Transactional
    public Pessoa salvar(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }
    
    @Transactional
    public void deletar(Long id) {
        pessoaRepository.deleteById(id);
    }
    
    public List<Pessoa> buscarPorTipo(TipoPessoa tipo) {
        return pessoaRepository.findByTipo(tipo);
    }
    
    @Transactional
    public void depositar(Long pessoaId, BigDecimal valor, String descricao) throws Exception {
        Optional<Pessoa> pessoaOpt = buscarPorId(pessoaId);
        
        if (!pessoaOpt.isPresent()) {
            throw new Exception("Pessoa não encontrada");
        }
        
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Valor deve ser positivo");
        }
        
        Pessoa pessoa = pessoaOpt.get();
        pessoa.depositar(valor);
        salvar(pessoa);
        
        // Registra transação
        transacaoService.registrarTransacao(pessoa, TipoTransacao.DEPOSITO, valor, descricao);
    }
    
    @Transactional
    public void sacar(Long pessoaId, BigDecimal valor, String descricao) throws Exception {
        Optional<Pessoa> pessoaOpt = buscarPorId(pessoaId);
        
        if (!pessoaOpt.isPresent()) {
            throw new Exception("Pessoa não encontrada");
        }
        
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Valor deve ser positivo");
        }
        
        Pessoa pessoa = pessoaOpt.get();
        
        if (!pessoa.sacar(valor)) {
            throw new Exception("Saldo insuficiente");
        }
        
        salvar(pessoa);
        
        // Registra transação
        transacaoService.registrarTransacao(pessoa, TipoTransacao.SAQUE, valor, descricao);
    }
    
    @Transactional
    public void transferir(Long remetenteId, Long destinatarioId, BigDecimal valor, String descricao) throws Exception {
        Optional<Pessoa> remetenteOpt = buscarPorId(remetenteId);
        Optional<Pessoa> destinatarioOpt = buscarPorId(destinatarioId);
        
        if (!remetenteOpt.isPresent() || !destinatarioOpt.isPresent()) {
            throw new Exception("Pessoa não encontrada");
        }
        
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Valor deve ser positivo");
        }
        
        Pessoa remetente = remetenteOpt.get();
        Pessoa destinatario = destinatarioOpt.get();
        
        if (!remetente.sacar(valor)) {
            throw new Exception("Saldo insuficiente");
        }
        
        destinatario.depositar(valor);
        
        salvar(remetente);
        salvar(destinatario);
        
        // Registra transações
        transacaoService.registrarTransacao(remetente, TipoTransacao.TRANSFERENCIA_ENVIADA, valor, "Transferência para: " + destinatario.getNome() + " - " + descricao);
        transacaoService.registrarTransacao(destinatario, TipoTransacao.TRANSFERENCIA_RECEBIDA, valor, "Transferência de: " + remetente.getNome() + " - " + descricao);
    }
    
    public void adicionarEndereco(Long pessoaId, Endereco endereco) throws Exception {
        Optional<Pessoa> pessoaOpt = buscarPorId(pessoaId);
        
        if (!pessoaOpt.isPresent()) {
            throw new Exception("Pessoa não encontrada");
        }
        
        Pessoa pessoa = pessoaOpt.get();
        pessoa.adicionarEndereco(endereco);
        salvar(pessoa);
    }
    
    public List<Pessoa> buscarPorNome(String nome) {
        return pessoaRepository.findByNomeContainingIgnoreCase(nome);
    }
    
    public BigDecimal calcularPatrimonioTotal(Long pessoaId) {
        Optional<Pessoa> pessoaOpt = buscarPorId(pessoaId);
        if (!pessoaOpt.isPresent()) {
            return BigDecimal.ZERO;
        }
        
        Pessoa pessoa = pessoaOpt.get();
        BigDecimal saldo = pessoa.getSaldo();        
        return saldo;
    }
}