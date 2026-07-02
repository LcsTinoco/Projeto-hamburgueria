package com.hamburgueria.Criacionais;

public class CardapioFastFactory implements CardapioFactory {
    @Override
    public Bebida criarBebida() {
        return new CocaCola();
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new BatataFrita();
    }
}
