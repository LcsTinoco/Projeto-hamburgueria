package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;
import java.util.ArrayList;
import java.util.List;


public class CozinhaObserver implements OuvintePedido {

    private final List<String> filaDeAvisos = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido, String novoEstado) {
        if ("RECEBIDO".equals(novoEstado) || "EM_PREPARO".equals(novoEstado)) {
            filaDeAvisos.add("Cozinha: preparar itens do pedido #" + pedido.getId());
        }
    }

    public List<String> getFilaDeAvisos() {
        return filaDeAvisos;
    }
}
