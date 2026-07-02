package com.hamburgueria.Criacionais;

public class XBacon implements Lanche {

    @Override
    public String getDescricao() {
        return "X-Bacon (pao, carne, queijo, bacon)";
    }

    @Override
    public double getPreco() {
        return 24.0;
    }
}
