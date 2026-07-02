package com.hamburgueria.Criacionais;

public class XBurguer implements Lanche {

    @Override
    public String getDescricao() {
        return "X-Burguer (pao, carne, queijo)";
    }

    @Override
    public double getPreco() {
        return 18.0;
    }
}
