package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Outros.VisitanteItem;

public class ItemSimples implements ItemPedido {

    private final String descricao;
    private final double preco;
    private final int calorias;

    public ItemSimples(String descricao, double preco, int calorias) {
        this.descricao = descricao;
        this.preco = preco;
        this.calorias = calorias;
    }

    public ItemSimples(String descricao, double preco) {
        this(descricao, preco, 0);
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    public int getCalorias() {
        return calorias;
    }

    @Override
    public void aceitar(VisitanteItem visitante) {
        visitante.visitar(this);
    }
}
