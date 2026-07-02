package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class ComandoAvancarEstado implements ComandoPedido {

    private final Pedido pedido;

    public ComandoAvancarEstado(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        pedido.avancarEstado();
    }

    @Override
    public void desfazer() {
        throw new UnsupportedOperationException("Nao e possivel desfazer o avanco de estado do pedido.");
    }

    @Override
    public String getDescricao() {
        return "Avancar estado do pedido #" + pedido.getId();
    }
}
