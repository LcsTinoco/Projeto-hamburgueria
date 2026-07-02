package com.hamburgueria.Criacionais;

public class CardapioSaudavelFactory implements CardapioFactory {
    @Override
    public Bebida criarBebida() {
        return new SucoNatural();
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new SaladaDeFrutas();
    }
}
