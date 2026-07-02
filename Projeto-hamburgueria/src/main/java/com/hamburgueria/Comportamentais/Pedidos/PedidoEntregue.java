package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class PedidoEntregue implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        throw new IllegalStateException("Pedido entregue ja chegou ao fim do fluxo.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("Pedido entregue nao pode ser cancelado.");
    }

    @Override
    public String getNome() {
        return "ENTREGUE";
    }
}
