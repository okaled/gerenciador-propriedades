package com.fatec.GerenciamentoPropriedades.dto;

public class CategoriaDTO {
    
    private Long id;
    private String tipo;
    private String descricao;
    
    // Construtores
    public CategoriaDTO() {
    }
    
    public CategoriaDTO(String tipo) {
        this.tipo = tipo;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}