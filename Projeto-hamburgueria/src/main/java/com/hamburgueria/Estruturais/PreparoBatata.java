package com.hamburgueria.Estruturais;

public class PreparoBatata extends Preparo {

    public PreparoBatata(Coccao coccao) {
        super(coccao);
    }

    @Override
    public String preparar() {
        return "Batata: " + coccao.cozinhar("porcao de batatas");
    }
}
