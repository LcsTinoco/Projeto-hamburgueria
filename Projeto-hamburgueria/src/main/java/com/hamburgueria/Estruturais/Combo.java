package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Outros.VisitanteItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Combo implements ItemPedido {

    private final String nome;
    private final List<ItemPedido> itens = new ArrayList<>();
    private final double percentualDesconto;

    public Combo(String nome, double percentualDesconto) {
        this.nome = nome;
        this.percentualDesconto = percentualDesconto;
    }

    public Combo adicionarItem(ItemPedido item) {
        itens.add(item);
        return this;
    }

    public void removerItem(ItemPedido item) {
        itens.remove(item);
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public String getDescricao() {
        return nome + " (combo com " + itens.size() + " itens)";
    }

    @Override
    public double getPreco() {
        double subtotal = itens.stream().mapToDouble(ItemPedido::getPreco).sum();
        return subtotal * (1 - percentualDesconto);
    }

    @Override
    public void aceitar(VisitanteItem visitante) {
        visitante.visitar(this);
        for (ItemPedido filho : itens) {
            filho.aceitar(visitante);
        }
    }
}
