package com.hamburgueria.Comportamentais.Outros;

public class EstacaoMontagem {

    private final Mediador mediador;

    public EstacaoMontagem(Mediador mediador) {
        this.mediador = mediador;
    }

    public void montarLanche() {
        mediador.notificar("MONTAGEM_PRONTA", this);
    }
}
