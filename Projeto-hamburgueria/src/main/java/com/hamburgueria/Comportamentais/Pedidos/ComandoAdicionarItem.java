package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.ItemLinha;
import com.hamburgueria.model.Pedido;

public class ComandoAdicionarItem implements ComandoPedido {

    private final Pedido pedido;
    private final ItemLinha item;

    public ComandoAdicionarItem(Pedido pedido, ItemLinha item) {
        this.pedido = pedido;
        this.item = item;
    }

    @Override
    public void executar() {
        pedido.adicionarItem(item);
    }

    @Override
    public void desfazer() {
        pedido.removerItem(item);
    }

    @Override
    public String getDescricao() {
        return "Adicionar item: " + item.getDescricao();
    }
}
