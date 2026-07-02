package com.hamburgueria.Comportamentais.Outros;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;


public class CardapioIterator implements Iterator<ItemCardapio> {

    private final List<ItemCardapio> itens;
    private int posicaoAtual = 0;

    public CardapioIterator(List<ItemCardapio> itens) {
        this.itens = itens;
    }

    @Override
    public boolean hasNext() {
        return posicaoAtual < itens.size();
    }

    @Override
    public ItemCardapio next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Nao ha mais itens no cardapio.");
        }
        return itens.get(posicaoAtual++);
    }
}
