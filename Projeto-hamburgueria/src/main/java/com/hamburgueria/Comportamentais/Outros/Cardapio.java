package com.hamburgueria.Comportamentais.Outros;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Cardapio implements Iterable<ItemCardapio> {

    private final List<ItemCardapio> itens = new ArrayList<>();

    public void adicionarItem(ItemCardapio item) {
        itens.add(item);
    }

    @Override
    public Iterator<ItemCardapio> iterator() {
        return new CardapioIterator(itens);
    }

    public Iterator<ItemCardapio> iteradorVegetariano() {
        return new IteradorVegetariano(itens);
    }

    public int quantidadeDeItens() {
        return itens.size();
    }
}
