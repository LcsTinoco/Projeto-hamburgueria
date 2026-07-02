package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class HamburguerBuilderTest {

    @Test
    void deveConstruirHamburguerApenasComPao() {
        Hamburguer h = HamburguerBuilder.novo().comPao("Brioche").build();

        assertEquals("Brioche", h.getPao());
        assertNull(h.getCarne());
        assertNull(h.getQueijo());
        assertTrue(h.getExtras().isEmpty());
        assertEquals(8.0, h.calcularPreco(), 0.0001);
    }

    @Test
    void devecalcularPrecoSomandoCarneQueijoEExtras() {
        Hamburguer h = HamburguerBuilder.novo()
                .comPao("Brioche")
                .comCarne("Bovina 150g")
                .comQueijo("Cheddar")
                .adicionarExtra("Alface")
                .adicionarExtra("Tomate")
                .build();

        assertEquals(28.0, h.calcularPreco(), 0.0001);
        assertEquals(2, h.getExtras().size());
    }

    @Test
    void deveLancarExcecaoQuandoNaoInformarPao() {
        HamburguerBuilder builder = HamburguerBuilder.novo().comCarne("Bovina 150g");

        IllegalStateException ex = assertThrows(IllegalStateException.class, builder::build);
        assertTrue(ex.getMessage().contains("pao"));
    }

    @Test
    void devePontoDaCarnePadraoSerAoPonto() {
        Hamburguer h = HamburguerBuilder.novo().comPao("Brioche").comCarne("Bovina").build();
        assertEquals("ao ponto", h.getPontoDaCarne());
    }

    @Test
    void devePermitirSobrescreverPontoDaCarne() {
        Hamburguer h = HamburguerBuilder.novo()
                .comPao("Brioche")
                .comCarne("Bovina")
                .comPontoDaCarne("bem passado")
                .build();

        assertEquals("bem passado", h.getPontoDaCarne());
    }

    @Test
    void listaDeExtrasRetornadaDeveSerImutavel() {
        Hamburguer h = HamburguerBuilder.novo().comPao("Brioche").adicionarExtra("Bacon").build();

        assertThrows(UnsupportedOperationException.class, () -> h.getExtras().add("Ovo"));
    }

    @Test
    void deveSuportarEncadeamentoFluenteDoBuilder() {
        HamburguerBuilder builder = HamburguerBuilder.novo();
        assertSame(builder, builder.comPao("Brioche"));
    }
}
