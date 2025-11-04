package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.QuadroSocietario;

@Repository
public interface QuadroSocietarioRepository extends JpaRepository<QuadroSocietario, Long> {
    
    List<QuadroSocietario> findByPessoaJuridicaId(Long empresaId);
    List<QuadroSocietario> findByPessoaJuridicaIdAndPodeRepresentarTrue(Long empresaId);
}
