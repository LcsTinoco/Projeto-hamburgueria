package com.hamburgueria.Comportamentais.Pedidos;

import java.util.ArrayDeque;
import java.util.Deque;


public class HistoricoComandos {

    private final Deque<ComandoPedido> comandosExecutados = new ArrayDeque<>();

    public void executar(ComandoPedido comando) {
        comando.executar();
        comandosExecutados.push(comando);
    }

    public void desfazerUltimo() {
        if (comandosExecutados.isEmpty()) {
            throw new IllegalStateException("Nao ha comandos para desfazer.");
        }
        ComandoPedido ultimo = comandosExecutados.pop();
        ultimo.desfazer();
    }

    public int quantidadeDeComandosExecutados() {
        return comandosExecutados.size();
    }
}
