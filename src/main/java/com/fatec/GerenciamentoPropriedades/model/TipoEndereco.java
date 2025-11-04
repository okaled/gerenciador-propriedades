package com.fatec.GerenciamentoPropriedades.model;

public enum TipoEndereco {
    COLETA("Coleta"),
    ADMINISTRACAO("Administração"),
    ENTREGA("Entrega"),
    RESIDENCIAL("Residencial"),
    COMERCIAL("Comercial"),
    CORRESPONDENCIA("Correspondência"),
    ATIVO("Localização do Ativo");
    
    private final String descricao;
    
    TipoEndereco(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
