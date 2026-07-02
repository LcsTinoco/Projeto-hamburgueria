package com.hamburgueria.Comportamentais.Pedidos;

public class PagamentoPix implements EstrategiaPagamento {

    @Override
    public boolean pagar(double valor) {
        return valor > 0;
    }

    @Override
    public String getDescricao() {
        return "Pix";
    }
}
