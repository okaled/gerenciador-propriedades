package com.fatec.GerenciamentoPropriedades.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class QuadroSocietario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "pessoa_juridica_id")
    private PessoaJuridica pessoaJuridica;
    
    @ManyToOne
    @JoinColumn(name = "socio_id")
    private PessoaFisica socio;
    
    @Column(precision = 5, scale = 2)
    private BigDecimal percentualParticipacao;
    
    private String cargo;
    private Boolean podeRepresentar = false;
    
    // Construtores
    public QuadroSocietario() {
    }
    
    public QuadroSocietario(PessoaJuridica pessoaJuridica, PessoaFisica socio, BigDecimal percentual) {
        this.pessoaJuridica = pessoaJuridica;
        this.socio = socio;
        this.percentualParticipacao = percentual;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public PessoaJuridica getPessoaJuridica() {
        return pessoaJuridica;
    }
    
    public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
        this.pessoaJuridica = pessoaJuridica;
    }
    
    public PessoaFisica getSocio() {
        return socio;
    }
    
    public void setSocio(PessoaFisica socio) {
        this.socio = socio;
    }
    
    public BigDecimal getPercentualParticipacao() {
        return percentualParticipacao;
    }
    
    public void setPercentualParticipacao(BigDecimal percentualParticipacao) {
        this.percentualParticipacao = percentualParticipacao;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public Boolean getPodeRepresentar() {
        return podeRepresentar;
    }
    
    public void setPodeRepresentar(Boolean podeRepresentar) {
        this.podeRepresentar = podeRepresentar;
    }
}