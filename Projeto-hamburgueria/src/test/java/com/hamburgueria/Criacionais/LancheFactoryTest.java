package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class LancheFactoryTest {

    @Test
    void xBurguerFactoryDeveCriarXBurguer() {
        Lanche lanche = new XBurguerFactory().criarLanche();

        assertTrue(lanche instanceof XBurguer);
        assertEquals(18.0, lanche.getPreco(), 0.0001);
        assertEquals("X-Burguer (pao, carne, queijo)", lanche.getDescricao());
    }

    @Test
    void xSaladaFactoryDeveCriarXSalada() {
        Lanche lanche = new XSaladaFactory().criarLanche();

        assertTrue(lanche instanceof XSalada);
        assertEquals(21.0, lanche.getPreco(), 0.0001);
    }

    @Test
    void xBaconFactoryDeveCriarXBacon() {
        Lanche lanche = new XBaconFactory().criarLanche();

        assertTrue(lanche instanceof XBacon);
        assertEquals(24.0, lanche.getPreco(), 0.0001);
    }

    @Test
    void pedirLancheDeveDelegarParaCriarLancheDaSubclasse() {
        LancheFactory factory = new XBaconFactory();
        Lanche lanche = factory.pedirLanche();

        assertTrue(lanche instanceof XBacon);
    }

    @Test
    void fabricasDiferentesDevemProduzirLanchesDeTiposDiferentes() {
        Lanche a = new XBurguerFactory().criarLanche();
        Lanche b = new XSaladaFactory().criarLanche();

        assertNotEquals(a.getClass(), b.getClass());
    }
}
