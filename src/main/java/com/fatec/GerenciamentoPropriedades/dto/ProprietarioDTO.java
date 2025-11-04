package com.fatec.GerenciamentoPropriedades.dto;

public class ProprietarioDTO {
    private Long id;
    private PessoaDTO pessoa;
    private PropriedadeDTO propriedade;
    private Integer quotas;

    public ProprietarioDTO() {}

    public ProprietarioDTO(Long id, PessoaDTO pessoa, PropriedadeDTO propriedade, Integer quotas) {
        this.id = id;
        this.pessoa = pessoa;
        this.propriedade = propriedade;
        this.quotas = quotas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PessoaDTO getPessoa() {
        return pessoa;
    }

    public void setPessoa(PessoaDTO pessoa) {
        this.pessoa = pessoa;
    }

    public PropriedadeDTO getPropriedade() {
        return propriedade;
    }

    public void setPropriedade(PropriedadeDTO propriedade) {
        this.propriedade = propriedade;
    }

    public Integer getQuotas() {
        return quotas;
    }

    public void setQuotas(Integer quotas) {
        this.quotas = quotas;
    }
}