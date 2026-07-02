package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;
import java.util.ArrayList;
import java.util.List;


public class EntregadorObserver implements OuvintePedido {

    private final List<String> entregasDespachadas = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido, String novoEstado) {
        if ("PRONTO".equals(novoEstado)) {
            entregasDespachadas.add("Entregador escalado para o pedido #" + pedido.getId());
        }
    }

    public List<String> getEntregasDespachadas() {
        return entregasDespachadas;
    }
}
