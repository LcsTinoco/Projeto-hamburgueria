package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public class DescontoPadrao extends ManipuladorDesconto {

    @Override
    protected boolean aplicarDescontoSeAplicavel(Pedido pedido) {
        pedido.aplicarDesconto(0.0);
        return true;
    }
}
