package com.hamburgueria.Comportamentais.Pedidos;

import java.util.ArrayDeque;
import java.util.Deque;


public class HistoricoPedido {

    private final Deque<PedidoMemento> pilhaDeSnapshots = new ArrayDeque<>();

    public void salvar(PedidoMemento memento) {
        pilhaDeSnapshots.push(memento);
    }

    public PedidoMemento desfazer() {
        if (pilhaDeSnapshots.isEmpty()) {
            throw new IllegalStateException("Nao ha snapshots para desfazer.");
        }
        return pilhaDeSnapshots.pop();
    }

    public boolean possuiHistorico() {
        return !pilhaDeSnapshots.isEmpty();
    }

    public int tamanho() {
        return pilhaDeSnapshots.size();
    }
}
