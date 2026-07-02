package com.hamburgueria.Comportamentais.Outros;

import com.hamburgueria.Estruturais.Combo;
import com.hamburgueria.Estruturais.ItemSimples;


public class VisitanteGeradorRecibo implements VisitanteItem {

    private final StringBuilder recibo = new StringBuilder();

    @Override
    public void visitar(ItemSimples item) {
        recibo.append("- ").append(item.getDescricao())
            .append(" ... R$ ").append(String.format("%.2f", item.getPreco()))
            .append("\n");
    }

    @Override
    public void visitar(Combo combo) {
        recibo.append("[Combo] ").append(combo.getDescricao())
            .append(" ... R$ ").append(String.format("%.2f", combo.getPreco()))
            .append("\n");
    }

    public String getRecibo() {
        return recibo.toString();
    }
}
