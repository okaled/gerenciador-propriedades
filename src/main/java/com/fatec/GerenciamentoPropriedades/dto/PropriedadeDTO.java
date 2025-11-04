package com.fatec.GerenciamentoPropriedades.dto;

import java.math.BigDecimal;

public class PropriedadeDTO {
    
    private Long id;
    private String nome;
    private String endereco;
    private BigDecimal valor;
    private Integer quotas;
    private Integer quotasDisponiveis;
    private CategoriaDTO categoria;
    
    // Construtores
    public PropriedadeDTO() {
    }
    
    public PropriedadeDTO(Long id, String nome, String endereco, BigDecimal valor, Integer quotas, Integer quotasDisponiveis) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.valor = valor;
        this.quotas = quotas;
        this.quotasDisponiveis = quotasDisponiveis;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public BigDecimal getValor() {
        return valor;
    }
    
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    
    public Integer getQuotas() {
        return quotas;
    }
    
    public void setQuotas(Integer quotas) {
        this.quotas = quotas;
    }
    
    public Integer getQuotasDisponiveis() {
        return quotasDisponiveis;
    }
    
    public void setQuotasDisponiveis(Integer quotasDisponiveis) {
        this.quotasDisponiveis = quotasDisponiveis;
    }
    
    public CategoriaDTO getCategoria() {
        return categoria;
    }
    
    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
    }
}