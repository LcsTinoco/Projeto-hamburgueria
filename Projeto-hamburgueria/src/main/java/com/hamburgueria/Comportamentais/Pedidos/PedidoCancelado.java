package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class PedidoCancelado implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        throw new IllegalStateException("Pedido cancelado nao pode avancar.");
    }

    @Override
    public void cancelar(Pedido pedido) {
    }

    @Override
    public String getNome() {
        return "CANCELADO";
    }
}
