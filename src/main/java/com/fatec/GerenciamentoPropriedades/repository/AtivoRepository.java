package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Ativo;
import com.fatec.GerenciamentoPropriedades.model.Categoria;

@Repository
public interface AtivoRepository extends JpaRepository<Ativo, Long> {
    List<Ativo> findByCategorias(Categoria categoria);
    List<Ativo> findByAcoesDisponiveisGreaterThan(Integer quantidade);
    List<Ativo> findByNomeContainingIgnoreCase(String nome);
}
