package com.fatec.GerenciamentoPropriedades.model;

public enum TipoTransacao {
    DEPOSITO("Depósito"),
    SAQUE("Saque"),
    COMPRA_ACOES("Compra de Ações"),
    VENDA_ACOES("Venda de Ações"),
    TRANSFERENCIA_RECEBIDA("Transferência Recebida"),
    TRANSFERENCIA_ENVIADA("Transferência Enviada");
    
    private final String descricao;
    
    TipoTransacao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
