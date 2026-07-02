package com.hamburgueria.Comportamentais.Outros;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;


public class IteradorVegetariano implements Iterator<ItemCardapio> {

    private final List<ItemCardapio> itens;
    private int posicaoAtual = 0;

    public IteradorVegetariano(List<ItemCardapio> itens) {
        this.itens = itens;
        avancarParaProximoVegetariano();
    }

    private void avancarParaProximoVegetariano() {
        while (posicaoAtual < itens.size() && !itens.get(posicaoAtual).isVegetariano()) {
            posicaoAtual++;
        }
    }

    @Override
    public boolean hasNext() {
        return posicaoAtual < itens.size();
    }

    @Override
    public ItemCardapio next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Nao ha mais itens vegetarianos.");
        }
        ItemCardapio item = itens.get(posicaoAtual);
        posicaoAtual++;
        avancarParaProximoVegetariano();
        return item;
    }
}
