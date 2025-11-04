package com.fatec.GerenciamentoPropriedades.model;

import jakarta.persistence.Entity;

@Entity
public class PessoaFisica extends Pessoa {
    
    private String cpf;
    private String rg;
    
    public PessoaFisica() {
        super();
        setTipo(TipoPessoa.FISICA);
    }
    
    public PessoaFisica(String nome, String cpf) {
        super(nome, TipoPessoa.FISICA);
        this.cpf = cpf;
    }
    
    // Getters e Setters
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getRg() {
        return rg;
    }
    
    public void setRg(String rg) {
        this.rg = rg;
    }
}