package com.hamburgueria.Comportamentais.Outros;

public class EstacaoGrelha {

    private final Mediador mediador;

    public EstacaoGrelha(Mediador mediador) {
        this.mediador = mediador;
    }

    public void grelharCarne() {
        mediador.notificar("GRELHA_PRONTA", this);
    }
}
