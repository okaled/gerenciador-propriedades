package com.fatec.GerenciamentoPropriedades.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Propriedade extends Ativo {

    private Integer quotas;
    private Integer quotasDisponiveis;
    
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    
    private String numeroRegistro;
    private Double areaTotal;
    private String tipoPropriedade;

    public Propriedade() {
        super();
    }
    
    public Propriedade(String nome, BigDecimal valor, String tipoPropriedade) {
        super(nome, valor);
        this.tipoPropriedade = tipoPropriedade;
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
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    public String getNumeroRegistro() {
        return numeroRegistro;
    }
    
    public void setNumeroRegistro(String numeroRegistro) {
        this.numeroRegistro = numeroRegistro;
    }
    
    public Double getAreaTotal() {
        return areaTotal;
    }
    
    public void setAreaTotal(Double areaTotal) {
        this.areaTotal = areaTotal;
    }
    
    public String getTipoPropriedade() {
        return tipoPropriedade;
    }
    
    public void setTipoPropriedade(String tipoPropriedade) {
        this.tipoPropriedade = tipoPropriedade;
    }
}
