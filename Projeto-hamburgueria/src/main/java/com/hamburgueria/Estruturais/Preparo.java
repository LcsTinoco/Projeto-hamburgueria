package com.hamburgueria.Estruturais;

public abstract class Preparo {

    protected final Coccao coccao;

    protected Preparo(Coccao coccao) {
        this.coccao = coccao;
    }

    public abstract String preparar();
}
