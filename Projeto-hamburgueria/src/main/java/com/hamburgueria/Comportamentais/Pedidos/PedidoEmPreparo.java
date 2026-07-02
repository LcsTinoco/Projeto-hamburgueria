package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class PedidoEmPreparo implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.mudarEstado(new PedidoPronto());
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("Pedido ja esta em preparo e nao pode mais ser cancelado.");
    }

    @Override
    public String getNome() {
        return "EM_PREPARO";
    }
}
