package com.hamburgueria.Criacionais;

public class XBaconFactory extends LancheFactory {
    @Override
    public Lanche criarLanche() {
        return new XBacon();
    }
}
