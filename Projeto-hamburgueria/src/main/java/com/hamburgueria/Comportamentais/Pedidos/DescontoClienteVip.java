package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;

public class DescontoClienteVip extends ManipuladorDesconto {

    private static final double PERCENTUAL = 0.10;

    @Override
    protected boolean aplicarDescontoSeAplicavel(Pedido pedido) {
        if (pedido.getCliente().isVip()) {
            pedido.aplicarDesconto(pedido.calcularSubtotal() * PERCENTUAL);
            return true;
        }
        return false;
    }
}
