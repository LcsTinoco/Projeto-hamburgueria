package com.hamburgueria.Comportamentais.Outros;

import java.util.Map;


public class InterpretadorPedido {

    private static final Map<String, Double> TABELA_DE_PRECOS = Map.of(
            "PAO", 8.0,
            "CARNE", 12.0,
            "QUEIJO", 3.0,
            "BACON", 5.0,
            "OVO", 3.0,
            "ALFACE", 1.5,
            "TOMATE", 1.5
    );

    public ExpressaoPedido interpretar(String textoPedido) {
        if (textoPedido == null || textoPedido.isBlank()) {
            throw new IllegalArgumentException("Texto de pedido vazio.");
        }

        ExpressaoComposta composta = new ExpressaoComposta();
        String[] tokens = textoPedido.split("\\+");

        for (String tokenBruto : tokens) {
            String token = tokenBruto.trim().toUpperCase();
            if (token.isEmpty()) {
                continue;
            }
            Double preco = TABELA_DE_PRECOS.get(token);
            if (preco == null) {
                throw new IllegalArgumentException("Ingrediente desconhecido na linguagem de pedidos: " + token);
            }
            composta.adicionar(new ExpressaoIngrediente(token, preco));
        }

        if (composta.quantidadeDeIngredientes() == 0) {
            throw new IllegalArgumentException("Nenhum ingrediente valido encontrado no texto.");
        }

        return composta;
    }
}
