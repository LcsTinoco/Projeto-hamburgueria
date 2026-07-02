package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CardapioFactoryTest {

    @Test
    void cardapioFastDeveProduzirCocaColaEBatataFrita() {
        CardapioFactory factory = new CardapioFastFactory();

        Bebida bebida = factory.criarBebida();
        Acompanhamento acompanhamento = factory.criarAcompanhamento();

        assertTrue(bebida instanceof CocaCola);
        assertTrue(acompanhamento instanceof BatataFrita);
        assertEquals(6.0, bebida.getPreco(), 0.0001);
        assertEquals(12.0, acompanhamento.getPreco(), 0.0001);
    }

    @Test
    void cardapioSaudavelDeveProduzirSucoNaturalESaladaDeFrutas() {
        CardapioFactory factory = new CardapioSaudavelFactory();

        Bebida bebida = factory.criarBebida();
        Acompanhamento acompanhamento = factory.criarAcompanhamento();

        assertTrue(bebida instanceof SucoNatural);
        assertTrue(acompanhamento instanceof SaladaDeFrutas);
        assertEquals(8.0, bebida.getPreco(), 0.0001);
        assertEquals(9.0, acompanhamento.getPreco(), 0.0001);
    }

    @Test
    void familiasDeProdutosNaoDevemSeMisturar() {
        CardapioFactory fast = new CardapioFastFactory();
        CardapioFactory saudavel = new CardapioSaudavelFactory();

        assertNotEquals(fast.criarBebida().getClass(), saudavel.criarBebida().getClass());
        assertNotEquals(fast.criarAcompanhamento().getClass(), saudavel.criarAcompanhamento().getClass());
    }
}
