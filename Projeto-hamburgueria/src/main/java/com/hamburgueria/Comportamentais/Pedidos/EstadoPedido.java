package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public interface EstadoPedido {

    void avancar(Pedido pedido);

    void cancelar(Pedido pedido);
    String getNome();
}
