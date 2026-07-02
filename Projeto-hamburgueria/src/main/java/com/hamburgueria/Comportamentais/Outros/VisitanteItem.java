package com.hamburgueria.Comportamentais.Outros;

import com.hamburgueria.Estruturais.Combo;
import com.hamburgueria.Estruturais.ItemSimples;


public interface VisitanteItem {

    void visitar(ItemSimples item);

    void visitar(Combo combo);
}
