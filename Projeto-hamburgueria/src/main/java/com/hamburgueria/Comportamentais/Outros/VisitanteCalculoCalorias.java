package com.hamburgueria.Comportamentais.Outros;

import com.hamburgueria.Estruturais.Combo;
import com.hamburgueria.Estruturais.ItemSimples;


public class VisitanteCalculoCalorias implements VisitanteItem {

    private int totalCalorias = 0;

    @Override
    public void visitar(ItemSimples item) {
        totalCalorias += item.getCalorias();
    }

    @Override
    public void visitar(Combo combo) {
    }

    public int getTotalCalorias() {
        return totalCalorias;
    }
}
