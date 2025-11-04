package com.fatec.GerenciamentoPropriedades.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

@Entity  // <- ESTA ANOTAÇÃO DEVE ESTAR PRESENTE
public class PessoaJuridica extends Pessoa {
    
    private String cnpj;
    private String inscricaoEstadual;
    private String razaoSocial;
    
    @OneToMany(mappedBy = "pessoaJuridica", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<QuadroSocietario> quadroSocietario = new ArrayList<>();
    
    public PessoaJuridica() {
        super();
        setTipo(TipoPessoa.JURIDICA);
    }
    
    public PessoaJuridica(String nome, String cnpj) {
        super(nome, TipoPessoa.JURIDICA);
        this.cnpj = cnpj;
        this.razaoSocial = nome;
    }
    
    public void adicionarSocio(PessoaFisica socio, java.math.BigDecimal percentual, String cargo) {
        QuadroSocietario qs = new QuadroSocietario(this, socio, percentual);
        qs.setCargo(cargo);
        this.quadroSocietario.add(qs);
    }
    
    public List<PessoaFisica> getSociosAtivos() {
        return quadroSocietario.stream()
            .map(QuadroSocietario::getSocio)
            .collect(Collectors.toList());
    }
    
    public List<PessoaFisica> getRepresentantesLegais() {
        return quadroSocietario.stream()
            .filter(qs -> qs.getPodeRepresentar())
            .map(QuadroSocietario::getSocio)
            .collect(Collectors.toList());
    }
    
    // Getters e Setters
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
    
    public List<QuadroSocietario> getQuadroSocietario() {
        return quadroSocietario;
    }
    
    public void setQuadroSocietario(List<QuadroSocietario> quadroSocietario) {
        this.quadroSocietario = quadroSocietario;
    }
}