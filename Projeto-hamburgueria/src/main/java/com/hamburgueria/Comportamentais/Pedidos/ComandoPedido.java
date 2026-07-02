package com.hamburgueria.Comportamentais.Pedidos;

public interface ComandoPedido {

    void executar();

    void desfazer();

    String getDescricao();
}
