package com.hamburgueria.Estruturais;

public final class IngredienteFlyweight {

    private final String nome;
    private final int calorias;
    private final double precoUnitario;

    public IngredienteFlyweight(String nome, int calorias, double precoUnitario) {
        this.nome = nome;
        this.calorias = calorias;
        this.precoUnitario = precoUnitario;
    }

    public String getNome() {
        return nome;
    }

    public int getCalorias() {
        return calorias;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }
}
