package com.hamburgueria.Criacionais;


public abstract class LancheFactory {

    public abstract Lanche criarLanche();

    public Lanche pedirLanche() {
        Lanche lanche = criarLanche();
        return lanche;
    }
}
