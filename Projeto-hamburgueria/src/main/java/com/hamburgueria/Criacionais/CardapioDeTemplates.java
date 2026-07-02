package com.hamburgueria.Criacionais;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CardapioDeTemplates {

    private final Map<String, HamburguerTemplate> templates = new HashMap<>();

    public CardapioDeTemplates() {
        templates.put("classico", new HamburguerTemplate(
                "Classico da Casa", "Brioche", "Bovina 150g", List.of("Alface", "Tomate")));
        templates.put("vegano", new HamburguerTemplate(
                "Vegano Supremo", "Integral", "Grao de bico", List.of("Rucula", "Tomate seco")));
    }

    public HamburguerTemplate obterCopia(String chave) {
        HamburguerTemplate original = templates.get(chave);
        if (original == null) {
            throw new IllegalArgumentException("Template nao encontrado: " + chave);
        }
        return original.clonar();
    }
}
