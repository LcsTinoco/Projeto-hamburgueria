package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class PrototypeTest {

    @Test
    void clonarDeveCriarNovaInstanciaComMesmosDados() {
        HamburguerTemplate original = new HamburguerTemplate(
                "Classico", "Brioche", "Bovina 150g", List.of("Alface", "Tomate"));

        HamburguerTemplate copia = original.clonar();

        assertNotSame(original, copia);
        assertEquals(original.getNome(), copia.getNome());
        assertEquals(original.getPao(), copia.getPao());
        assertEquals(original.getCarne(), copia.getCarne());
        assertEquals(original.getExtras(), copia.getExtras());
    }

    @Test
    void alterarCopiaNaoDeveAfetarOriginal() {
        HamburguerTemplate original = new HamburguerTemplate(
                "Classico", "Brioche", "Bovina 150g", List.of("Alface"));

        HamburguerTemplate copia = original.clonar();
        copia.adicionarExtra("Bacon");
        copia.renomear("Classico Bacon");

        assertEquals(1, original.getExtras().size());
        assertEquals(2, copia.getExtras().size());
        assertEquals("Classico", original.getNome());
        assertEquals("Classico Bacon", copia.getNome());
    }

    @Test
    void cardapioDeTemplatesDeveRetornarCopiaIndependenteACadaChamada() {
        CardapioDeTemplates cardapio = new CardapioDeTemplates();

        HamburguerTemplate copia1 = cardapio.obterCopia("classico");
        copia1.adicionarExtra("Bacon extra");

        HamburguerTemplate copia2 = cardapio.obterCopia("classico");

        assertNotSame(copia1, copia2);
        assertEquals(2, copia2.getExtras().size(), "template original nao deveria ter sido alterado");
    }

    @Test
    void obterCopiaComChaveInexistenteDeveLancarExcecao() {
        CardapioDeTemplates cardapio = new CardapioDeTemplates();
        assertThrows(IllegalArgumentException.class, () -> cardapio.obterCopia("inexistente"));
    }
}
