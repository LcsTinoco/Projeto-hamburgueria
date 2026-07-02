package com.hamburgueria.Comportamentais.Pedidos;

public interface EstrategiaPagamento {
    boolean pagar(double valor);

    String getDescricao();
}
