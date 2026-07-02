package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;

public class DescontoPedidoGrande extends ManipuladorDesconto {

    private static final double VALOR_MINIMO = 100.0;
    private static final double PERCENTUAL = 0.05;

    @Override
    protected boolean aplicarDescontoSeAplicavel(Pedido pedido) {
        if (pedido.calcularSubtotal() >= VALOR_MINIMO) {
            pedido.aplicarDesconto(pedido.calcularSubtotal() * PERCENTUAL);
            return true;
        }
        return false;
    }
}
