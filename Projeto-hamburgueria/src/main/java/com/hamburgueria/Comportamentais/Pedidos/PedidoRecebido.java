package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class PedidoRecebido implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.mudarEstado(new PedidoEmPreparo());
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.mudarEstado(new PedidoCancelado());
    }

    @Override
    public String getNome() {
        return "RECEBIDO";
    }
}
