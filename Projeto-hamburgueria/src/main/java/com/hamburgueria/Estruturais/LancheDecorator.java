package com.hamburgueria.Estruturais;

import com.hamburgueria.Criacionais.Lanche;


public abstract class LancheDecorator implements Lanche {

    protected final Lanche lancheDecorado;

    protected LancheDecorator(Lanche lancheDecorado) {
        this.lancheDecorado = lancheDecorado;
    }

    @Override
    public double getPreco() {
        return lancheDecorado.getPreco();
    }

    @Override
    public String getDescricao() {
        return lancheDecorado.getDescricao();
    }
}
