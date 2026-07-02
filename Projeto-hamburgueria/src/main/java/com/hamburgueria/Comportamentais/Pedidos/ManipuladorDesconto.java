package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public abstract class ManipuladorDesconto {

    private ManipuladorDesconto proximo;

    public ManipuladorDesconto definirProximo(ManipuladorDesconto proximo) {
        this.proximo = proximo;
        return proximo; 
    }

    public final void processar(Pedido pedido) {
        boolean tratado = aplicarDescontoSeAplicavel(pedido);
        if (!tratado && proximo != null) {
            proximo.processar(pedido);
        }
    }

    protected abstract boolean aplicarDescontoSeAplicavel(Pedido pedido);
}
