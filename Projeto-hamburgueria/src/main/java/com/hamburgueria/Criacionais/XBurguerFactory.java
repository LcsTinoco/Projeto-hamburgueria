package com.hamburgueria.Criacionais;

public class XBurguerFactory extends LancheFactory {
    @Override
    public Lanche criarLanche() {
        return new XBurguer();
    }
}
