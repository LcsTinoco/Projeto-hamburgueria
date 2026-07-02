package com.hamburgueria.Estruturais;

import java.util.HashMap;
import java.util.Map;


public class FabricaDeIngredientes {

    private final Map<String, IngredienteFlyweight> cache = new HashMap<>();
    private int totalDeObjetosCriados = 0;

    public IngredienteFlyweight obterIngrediente(String nome, int calorias, double precoUnitario) {
        String chave = nome.toLowerCase();
        return cache.computeIfAbsent(chave, k -> {
            totalDeObjetosCriados++;
            return new IngredienteFlyweight(nome, calorias, precoUnitario);
        });
    }

    public int getTotalDeObjetosCriados() {
        return totalDeObjetosCriados;
    }

    public int getQuantidadeDeTiposDistintos() {
        return cache.size();
    }
}
