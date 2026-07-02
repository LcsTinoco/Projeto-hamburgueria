package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CozinheiroTest {

    private final Cozinheiro cozinheiro = new Cozinheiro();

    @Test
    void montarXBurguerClassicoDeveMontarComIngredientesEsperados() {
        Hamburguer h = cozinheiro.montarXBurguerClassico();

        assertEquals("Brioche", h.getPao());
        assertEquals("Bovina 150g", h.getCarne());
        assertEquals("Cheddar", h.getQueijo());
        assertEquals(2, h.getExtras().size());
        assertEquals(28.0, h.calcularPreco(), 0.0001);
    }

    @Test
    void montarVeggieDuploQueijoDeveMontarComIngredientesEsperados() {
        Hamburguer h = cozinheiro.montarVeggieDuploQueijo();

        assertEquals("Integral", h.getPao());
        assertEquals("Grao de bico", h.getCarne());
        assertEquals("Cheddar", h.getQueijo());
        assertTrue(h.getExtras().contains("Queijo extra"));
        assertTrue(h.getExtras().contains("Rucula"));
        assertEquals(28.0, h.calcularPreco(), 0.0001);
    }
}
