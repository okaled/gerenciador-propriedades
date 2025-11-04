package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Pessoa;
import com.fatec.GerenciamentoPropriedades.model.Propriedade;
import com.fatec.GerenciamentoPropriedades.model.Proprietario;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {
    
    List<Proprietario> findByPessoa(Pessoa pessoa);
    
    List<Proprietario> findByPropriedade(Propriedade propriedade);
    
    Optional<Proprietario> findByPessoaAndPropriedade(Pessoa pessoa, Propriedade propriedade);
    
    @Query("SELECT p FROM Proprietario p WHERE p.pessoa.id = ?1")
    List<Proprietario> findByPessoaId(Long pessoaId);
    
    @Query("SELECT p FROM Proprietario p WHERE p.propriedade.id = ?1")
    List<Proprietario> findByPropriedadeId(Long propriedadeId);
}