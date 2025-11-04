package com.fatec.GerenciamentoPropriedades.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Propriedade;

@Repository
public interface PropriedadeRepository extends JpaRepository<Propriedade, Long> {
    
    List<Propriedade> findByValorBetween(BigDecimal valorMin, BigDecimal valorMax);
    
    @Query("SELECT p FROM Propriedade p WHERE p.quotasDisponiveis > 0")
    List<Propriedade> findPropriedadesDisponiveis();
    
    @Query("SELECT p FROM Propriedade p WHERE p.quotasDisponiveis >= ?1")
    List<Propriedade> findByQuotasDisponiveisGreaterThanEqual(Integer quotas);
}