package com.hamburgueria.Estruturais;

import com.hamburgueria.Criacionais.Lanche;

public class ComOvo extends LancheDecorator {

    public ComOvo(Lanche lancheDecorado) {
        super(lancheDecorado);
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 3.0;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + ovo";
    }
}
