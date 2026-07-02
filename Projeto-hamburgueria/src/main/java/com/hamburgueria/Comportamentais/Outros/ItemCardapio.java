package com.hamburgueria.Comportamentais.Outros;

public class ItemCardapio {

    private final String nome;
    private final double preco;
    private final boolean vegetariano;

    public ItemCardapio(String nome, double preco, boolean vegetariano) {
        this.nome = nome;
        this.preco = preco;
        this.vegetariano = vegetariano;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isVegetariano() {
        return vegetariano;
    }
}
