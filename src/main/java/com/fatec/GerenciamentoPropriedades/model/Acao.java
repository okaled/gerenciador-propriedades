package com.fatec.GerenciamentoPropriedades.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Acao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa proprietario;
    
    @ManyToOne
    @JoinColumn(name = "ativo_id")
    private Ativo ativo;
    
    private Integer quantidade;
    
    @Column(precision = 19, scale = 2)
    private BigDecimal valorPago; // Valor total pago pelas ações
    
    @Column(precision = 19, scale = 4)
    private BigDecimal valorPorAcao; // Valor unitário por ação
    
    private LocalDateTime dataAquisicao;
    
    // Construtores
    public Acao() {
        this.dataAquisicao = LocalDateTime.now();
    }
    
    public Acao(Pessoa proprietario, Ativo ativo, Integer quantidade, BigDecimal valorPorAcao) {
        this.proprietario = proprietario;
        this.ativo = ativo;
        this.quantidade = quantidade;
        this.valorPorAcao = valorPorAcao;
        this.valorPago = valorPorAcao.multiply(BigDecimal.valueOf(quantidade));
        this.dataAquisicao = LocalDateTime.now();
    }
    
    // Métodos de negócio
    public BigDecimal calcularValorTotal() {
        return valorPorAcao.multiply(BigDecimal.valueOf(quantidade));
    }
    
    public double calcularPercentualPropriedade() {
        if (ativo.getTotalAcoes() == 0) return 0.0;
        return (quantidade.doubleValue() / ativo.getTotalAcoes().doubleValue()) * 100.0;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Pessoa getProprietario() {
        return proprietario;
    }
    
    public void setProprietario(Pessoa proprietario) {
        this.proprietario = proprietario;
    }
    
    public Ativo getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }
    
    public Integer getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
    
    public BigDecimal getValorPago() {
        return valorPago;
    }
    
    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }
    
    public BigDecimal getValorPorAcao() {
        return valorPorAcao;
    }
    
    public void setValorPorAcao(BigDecimal valorPorAcao) {
        this.valorPorAcao = valorPorAcao;
    }
    
    public LocalDateTime getDataAquisicao() {
        return dataAquisicao;
    }
    
    public void setDataAquisicao(LocalDateTime dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }
}
