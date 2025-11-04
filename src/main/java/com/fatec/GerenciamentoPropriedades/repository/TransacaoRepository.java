package com.fatec.GerenciamentoPropriedades.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.TipoTransacao;
import com.fatec.GerenciamentoPropriedades.model.Transacao;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findByPessoaId(Long pessoaId);
    List<Transacao> findByTipo(TipoTransacao tipo);
    List<Transacao> findByDataTransacaoBetween(LocalDateTime inicio, LocalDateTime fim);
    List<Transacao> findByPessoaIdAndTipo(Long pessoaId, TipoTransacao tipo);
    List<Transacao> findByPessoaIdAndDataTransacaoBetweenOrderByDataTransacaoDesc(Long pessoaId, LocalDateTime inicio, LocalDateTime fim);
    List<Transacao> findTop10ByOrderByDataTransacaoDesc();
}
