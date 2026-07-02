package com.hamburgueria.Comportamentais.Outros;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Iterator;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;


class CardapioIteratorTest {

    private Cardapio cardapio;

    @BeforeEach
    void montarCardapio() {
        cardapio = new Cardapio();
        cardapio.adicionarItem(new ItemCardapio("X-Burguer", 18.0, false));
        cardapio.adicionarItem(new ItemCardapio("Salada Vegana", 15.0, true));
        cardapio.adicionarItem(new ItemCardapio("X-Bacon", 24.0, false));
        cardapio.adicionarItem(new ItemCardapio("Wrap Vegetariano", 17.0, true));
    }

    @Test
    void iteradorPadraoDevePercorrerTodosOsItensNaOrdemInserida() {
        int contador = 0;
        for (ItemCardapio item : cardapio) {
            contador++;
        }
        assertEquals(4, contador);
    }

    @Test
    void iteradorPadraoDeveLancarExcecaoAposUltimoElemento() {
        Iterator<ItemCardapio> it = cardapio.iterator();
        while (it.hasNext()) {
            it.next();
        }
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void iteradorVegetarianoDeveRetornarApenasItensVegetarianos() {
        Iterator<ItemCardapio> it = cardapio.iteradorVegetariano();

        assertTrue(it.hasNext());
        assertEquals("Salada Vegana", it.next().getNome());

        assertTrue(it.hasNext());
        assertEquals("Wrap Vegetariano", it.next().getNome());

        assertFalse(it.hasNext());
    }

    @Test
    void quantidadeDeItensDeveRefletirTotalAdicionado() {
        assertEquals(4, cardapio.quantidadeDeItens());
    }
}
