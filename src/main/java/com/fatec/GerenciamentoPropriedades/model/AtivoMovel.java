package com.fatec.GerenciamentoPropriedades.model;

import jakarta.persistence.Entity;

@Entity
public class AtivoMovel extends Ativo {
    
    private String numeroSerie;
    private String marca;
    private String modelo;
    private Integer ano;
    private String tipoAtivo;
    
    public AtivoMovel() {
        super();
    }
    
    public AtivoMovel(String nome, java.math.BigDecimal valor, String tipoAtivo) {
        super(nome, valor);
        this.tipoAtivo = tipoAtivo;
    }
    
    // Getters e Setters
    public String getNumeroSerie() {
        return numeroSerie;
    }
    
    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public Integer getAno() {
        return ano;
    }
    
    public void setAno(Integer ano) {
        this.ano = ano;
    }
    
    public String getTipoAtivo() {
        return tipoAtivo;
    }
    
    public void setTipoAtivo(String tipoAtivo) {
        this.tipoAtivo = tipoAtivo;
    }
}