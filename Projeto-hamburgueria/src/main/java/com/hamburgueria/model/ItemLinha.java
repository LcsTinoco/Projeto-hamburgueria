package com.hamburgueria.model;


public class ItemLinha {

    private final String descricao;
    private final double preco;

    public ItemLinha(String descricao, double preco) {
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return descricao + " - R$ " + String.format("%.2f", preco);
    }
}
