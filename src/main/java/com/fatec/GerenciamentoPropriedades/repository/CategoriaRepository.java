package com.fatec.GerenciamentoPropriedades.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.fatec.GerenciamentoPropriedades.model.Categoria;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    
    Optional<Categoria> findByTipo(String tipo);
    
    @Query("SELECT c FROM Categoria c WHERE LOWER(c.tipo) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Categoria> findByTipoContainingIgnoreCase(String tipo);
    
    boolean existsByTipo(String tipo);
}