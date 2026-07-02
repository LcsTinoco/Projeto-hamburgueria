package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;


public interface OuvintePedido {

    void atualizar(Pedido pedido, String novoEstado);
}
