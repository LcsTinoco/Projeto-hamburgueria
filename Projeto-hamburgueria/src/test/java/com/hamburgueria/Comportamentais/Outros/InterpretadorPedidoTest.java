package com.hamburgueria.Comportamentais.Outros;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class InterpretadorPedidoTest {

    private final InterpretadorPedido interpretador = new InterpretadorPedido();

    @Test
    void deveInterpretarUmUnicoIngrediente() {
        ExpressaoPedido expressao = interpretador.interpretar("PAO");
        assertEquals(8.0, expressao.interpretar(), 0.0001);
        assertEquals("PAO", expressao.descrever());
    }

    @Test
    void deveSomarPrecosDeVariosIngredientes() {
        ExpressaoPedido expressao = interpretador.interpretar("PAO+CARNE+QUEIJO");

        assertEquals(23.0, expressao.interpretar(), 0.0001); // 8 + 12 + 3
        assertEquals("PAO + CARNE + QUEIJO", expressao.descrever());
    }

    @Test
    void deveSerCaseInsensitiveETolerarEspacos() {
        ExpressaoPedido expressao = interpretador.interpretar("  pao + carne  ");
        assertEquals(20.0, expressao.interpretar(), 0.0001);
    }

    @Test
    void deveLancarExcecaoParaIngredienteDesconhecido() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("PAO+PRESUNTO"));
    }

    @Test
    void deveLancarExcecaoParaTextoVazioOuNulo() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar(""));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("   "));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar(null));
    }

    @Test
    void deveLancarExcecaoQuandoNenhumIngredienteValidoForEncontrado() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("+++"));
    }
}
