package com.hamburgueria.Criacionais;

import java.util.HashMap;
import java.util.Map;


public final class Estoque {

    private static volatile Estoque instancia;

    private final Map<String, Integer> quantidades = new HashMap<>();

    private Estoque() {
    }

    public static Estoque getInstance() {
        if (instancia == null) {
            synchronized (Estoque.class) {
                if (instancia == null) {
                    instancia = new Estoque();
                }
            }
        }
        return instancia;
    }

    public void adicionarItem(String ingrediente, int quantidade) {
        quantidades.merge(ingrediente.toLowerCase(), quantidade, Integer::sum);
    }

    public void removerItem(String ingrediente, int quantidade) {
        String chave = ingrediente.toLowerCase();
        int atual = quantidades.getOrDefault(chave, 0);
        if (atual < quantidade) {
            throw new IllegalStateException("Estoque insuficiente de " + ingrediente);
        }
        quantidades.put(chave, atual - quantidade);
    }

    public int consultarQuantidade(String ingrediente) {
        return quantidades.getOrDefault(ingrediente.toLowerCase(), 0);
    }

    public boolean possuiDisponivel(String ingrediente, int quantidade) {
        return consultarQuantidade(ingrediente) >= quantidade;
    }

    public void reiniciar() {
        quantidades.clear();
    }
}
