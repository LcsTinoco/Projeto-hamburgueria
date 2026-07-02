package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Outros.VisitanteItem;


public interface ItemPedido {

    String getDescricao();

    double getPreco();

    void aceitar(VisitanteItem visitante);
}
