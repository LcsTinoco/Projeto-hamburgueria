package com.hamburgueria.Estruturais;

public class PreparoHamburguer extends Preparo {

    public PreparoHamburguer(Coccao coccao) {
        super(coccao);
    }

    @Override
    public String preparar() {
        return "Hamburguer: " + coccao.cozinhar("disco de carne");
    }
}
