package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.ItemLinha;
import java.util.Collections;
import java.util.List;


public final class PedidoMemento {

    private final List<ItemLinha> itensSalvos;

    public PedidoMemento(List<ItemLinha> itensSalvos) {
        this.itensSalvos = Collections.unmodifiableList(List.copyOf(itensSalvos));
    }

    public List<ItemLinha> getItensSalvos() {
        return itensSalvos;
    }
}
