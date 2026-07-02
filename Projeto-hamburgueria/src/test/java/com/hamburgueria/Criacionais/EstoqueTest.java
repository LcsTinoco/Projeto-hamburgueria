package com.hamburgueria.Criacionais;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class EstoqueTest {

    private final Estoque estoque = Estoque.getInstance();

    @BeforeEach
    void limparEstoque() {
        estoque.reiniciar();
    }

    @Test
    void getInstanceDeveSempreRetornarAMesmaInstancia() {
        Estoque outra = Estoque.getInstance();
        assertSame(estoque, outra);
    }

    @Test
    void deveAdicionarEConsultarQuantidade() {
        estoque.adicionarItem("Pao", 50);
        assertEquals(50, estoque.consultarQuantidade("Pao"));
    }

    @Test
    void adicionarItemDeveSerCaseInsensitive() {
        estoque.adicionarItem("Queijo", 10);
        assertEquals(10, estoque.consultarQuantidade("QUEIJO"));
        assertEquals(10, estoque.consultarQuantidade("queijo"));
    }

    @Test
    void adicionarItemDuasVezesDeveSomarQuantidades() {
        estoque.adicionarItem("Carne", 20);
        estoque.adicionarItem("Carne", 5);
        assertEquals(25, estoque.consultarQuantidade("Carne"));
    }

    @Test
    void deveRemoverItemDoEstoque() {
        estoque.adicionarItem("Bacon", 10);
        estoque.removerItem("Bacon", 4);
        assertEquals(6, estoque.consultarQuantidade("Bacon"));
    }

    @Test
    void deveLancarExcecaoAoRemoverMaisDoQueDisponivel() {
        estoque.adicionarItem("Bacon", 3);
        assertThrows(IllegalStateException.class, () -> estoque.removerItem("Bacon", 10));
    }

    @Test
    void consultarQuantidadeDeItemInexistenteDeveSerZero() {
        assertEquals(0, estoque.consultarQuantidade("Inexistente"));
    }

    @Test
    void possuiDisponivelDeveRefletirQuantidadeAtual() {
        estoque.adicionarItem("Ovo", 5);
        assertTrue(estoque.possuiDisponivel("Ovo", 5));
        assertTrue(estoque.possuiDisponivel("Ovo", 3));
        assertFalse(estoque.possuiDisponivel("Ovo", 6));
    }

    @Test
    void reiniciarDeveLimparTodasAsQuantidades() {
        estoque.adicionarItem("Alface", 8);
        estoque.reiniciar();
        assertEquals(0, estoque.consultarQuantidade("Alface"));
    }
}
