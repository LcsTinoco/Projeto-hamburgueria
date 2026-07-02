package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class PedidoPronto implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.mudarEstado(new PedidoEntregue());
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("Pedido pronto nao pode mais ser cancelado.");
    }

    @Override
    public String getNome() {
        return "PRONTO";
    }
}
