package com.hamburgueria.Criacionais;

public class XSalada implements Lanche {

    @Override
    public String getDescricao() {
        return "X-Salada (pao, carne, queijo, alface, tomate)";
    }

    @Override
    public double getPreco() {
        return 21.0;
    }
}
