package com.hamburgueria.Estruturais;

import com.hamburgueria.Criacionais.Lanche;

public class ComQueijoExtra extends LancheDecorator {

    public ComQueijoExtra(Lanche lancheDecorado) {
        super(lancheDecorado);
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 4.0;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + queijo extra";
    }
}
