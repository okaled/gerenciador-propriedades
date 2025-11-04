package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Acao;

@Repository
public interface AcaoRepository extends JpaRepository<Acao, Long> {
    List<Acao> findByProprietarioId(Long proprietarioId);
    List<Acao> findByAtivoId(Long ativoId);
    List<Acao> findByProprietarioIdAndAtivoId(Long proprietarioId, Long ativoId);
}
