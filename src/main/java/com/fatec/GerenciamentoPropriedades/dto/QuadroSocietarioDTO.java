package com.fatec.GerenciamentoPropriedades.dto;

public class QuadroSocietarioDTO {
    private Long id;
    private Long juridicaId;
    private String juridicaNome;
    private Long socioId;
    private String socioNome;
    private Integer quotas;

    public QuadroSocietarioDTO() {}

    public QuadroSocietarioDTO(Long id, Long juridicaId, String juridicaNome, 
                              Long socioId, String socioNome, Integer quotas) {
        this.id = id;
        this.juridicaId = juridicaId;
        this.juridicaNome = juridicaNome;
        this.socioId = socioId;
        this.socioNome = socioNome;
        this.quotas = quotas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJuridicaId() {
        return juridicaId;
    }

    public void setJuridicaId(Long juridicaId) {
        this.juridicaId = juridicaId;
    }

    public String getJuridicaNome() {
        return juridicaNome;
    }

    public void setJuridicaNome(String juridicaNome) {
        this.juridicaNome = juridicaNome;
    }

    public Long getSocioId() {
        return socioId;
    }

    public void setSocioId(Long socioId) {
        this.socioId = socioId;
    }

    public String getSocioNome() {
        return socioNome;
    }

    public void setSocioNome(String socioNome) {
        this.socioNome = socioNome;
    }

    public Integer getQuotas() {
        return quotas;
    }

    public void setQuotas(Integer quotas) {
        this.quotas = quotas;
    }
}