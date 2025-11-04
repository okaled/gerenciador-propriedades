package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.TipoPessoa;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    List<Pessoa> findByTipo(TipoPessoa tipo);
    List<Pessoa> findByNomeContainingIgnoreCase(String nome);
}