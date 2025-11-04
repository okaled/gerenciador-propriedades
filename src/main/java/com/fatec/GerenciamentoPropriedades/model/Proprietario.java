package com.fatec.GerenciamentoPropriedades.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Proprietario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;
    
    @ManyToOne
    @JoinColumn(name = "propriedade_id")
    private Propriedade propriedade;
    
    private Integer quotas;
    private LocalDate dataAquisicao;
    
    // Construtores
    public Proprietario() {
        this.dataAquisicao = LocalDate.now();
    }
    
    public Proprietario(Pessoa pessoa, Propriedade propriedade, Integer quotas) {
        this.pessoa = pessoa;
        this.propriedade = propriedade;
        this.quotas = quotas;
        this.dataAquisicao = LocalDate.now();
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Pessoa getPessoa() {
        return pessoa;
    }
    
    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
    
    public Propriedade getPropriedade() {
        return propriedade;
    }
    
    public void setPropriedade(Propriedade propriedade) {
        this.propriedade = propriedade;
    }
    
    public Integer getQuotas() {
        return quotas;
    }
    
    public void setQuotas(Integer quotas) {
        this.quotas = quotas;
    }
    
    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }
    
    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }
}
