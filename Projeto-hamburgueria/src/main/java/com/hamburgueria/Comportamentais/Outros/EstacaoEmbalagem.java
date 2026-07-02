package com.hamburgueria.Comportamentais.Outros;

public class EstacaoEmbalagem {

    private final Mediador mediador;
    private boolean pedidoEmbalado = false;

    public EstacaoEmbalagem(Mediador mediador) {
        this.mediador = mediador;
    }

    public void embalar() {
        pedidoEmbalado = true;
        mediador.notificar("EMBALAGEM_PRONTA", this);
    }

    public boolean isPedidoEmbalado() {
        return pedidoEmbalado;
    }
}
