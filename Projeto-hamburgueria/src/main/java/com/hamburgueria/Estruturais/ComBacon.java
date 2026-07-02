package com.hamburgueria.Estruturais;

import com.hamburgueria.Criacionais.Lanche;

public class ComBacon extends LancheDecorator {

    public ComBacon(Lanche lancheDecorado) {
        super(lancheDecorado);
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 5.0;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + bacon extra";
    }
}
