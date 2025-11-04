package com.fatec.GerenciamentoPropriedades.dto;

import com.fatec.GerenciamentoPropriedades.model.TipoPessoa;

public class PessoaDTO {
    
    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private TipoPessoa tipo;
    
    // Campos específicos de Pessoa Física
    private String cpf;
    private String rg;
    
    // Campos específicos de Pessoa Jurídica
    private String cnpj;
    private String inscricaoEstadual;
    private String razaoSocial;
    
    // Construtores
    public PessoaDTO() {
    }
    
    public PessoaDTO(Long id, String nome, String telefone, String email, TipoPessoa tipo) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.tipo = tipo;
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
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public TipoPessoa getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoPessoa tipo) {
        this.tipo = tipo;
    }
    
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
    
    public String getCnpj() {
        return cnpj;
    }
    
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }
    
    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }
    
    public String getRazaoSocial() {
        return razaoSocial;
    }
    
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}