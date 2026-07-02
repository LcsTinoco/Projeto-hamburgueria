package com.hamburgueria.Criacionais;

public class XSaladaFactory extends LancheFactory {
    @Override
    public Lanche criarLanche() {
        return new XSalada();
    }
}
