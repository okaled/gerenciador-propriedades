package com.fatec.GerenciamentoPropriedades.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;
    
    @Enumerated(EnumType.STRING)
    private TipoTransacao tipo;
    
    @Column(precision = 19, scale = 2)
    private BigDecimal valor;
    
    private String descricao;
    private LocalDateTime dataTransacao;
    
    @ManyToOne
    @JoinColumn(name = "ativo_id")
    private Ativo ativo; // Nullable - só para transações de ações
    
    private Integer quantidadeAcoes; // Nullable - só para transações de ações
    
    // Construtores
    public Transacao() {
        this.dataTransacao = LocalDateTime.now();
    }
    
    public Transacao(Pessoa pessoa, TipoTransacao tipo, BigDecimal valor, String descricao) {
        this.pessoa = pessoa;
        this.tipo = tipo;
        this.valor = valor;
        this.descricao = descricao;
        this.dataTransacao = LocalDateTime.now();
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
    
    public TipoTransacao getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }
    
    public BigDecimal getValor() {
        return valor;
    }
    
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }
    
    public void setDataTransacao(LocalDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }
    
    public Ativo getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }
    
    public Integer getQuantidadeAcoes() {
        return quantidadeAcoes;
    }
    
    public void setQuantidadeAcoes(Integer quantidadeAcoes) {
        this.quantidadeAcoes = quantidadeAcoes;
    }
}
