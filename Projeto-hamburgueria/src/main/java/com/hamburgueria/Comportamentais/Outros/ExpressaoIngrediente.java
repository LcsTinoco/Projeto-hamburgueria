package com.hamburgueria.Comportamentais.Outros;

public class ExpressaoIngrediente implements ExpressaoPedido {

    private final String nome;
    private final double preco;

    public ExpressaoIngrediente(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double interpretar() {
        return preco;
    }

    @Override
    public String descrever() {
        return nome;
    }
}
