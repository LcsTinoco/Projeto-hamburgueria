package com.hamburgueria.Comportamentais.Pedidos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class EstrategiaPagamentoTest {

    @Test
    void pagamentoDinheiroDeveAprovarQuandoValorEntregueForSuficiente() {
        PagamentoDinheiro dinheiro = new PagamentoDinheiro(50.0);
        assertTrue(dinheiro.pagar(45.0));
    }

    @Test
    void pagamentoDinheiroDeveRecusarQuandoValorEntregueForInsuficiente() {
        PagamentoDinheiro dinheiro = new PagamentoDinheiro(20.0);
        assertFalse(dinheiro.pagar(45.0));
    }

    @Test
    void pagamentoDinheiroDeveCalcularTrocoCorretamente() {
        PagamentoDinheiro dinheiro = new PagamentoDinheiro(50.0);
        assertEquals(5.0, dinheiro.calcularTroco(45.0), 0.0001);
    }

    @Test
    void pagamentoDinheiroTrocoNaoDeveSerNegativo() {
        PagamentoDinheiro dinheiro = new PagamentoDinheiro(20.0);
        assertEquals(0.0, dinheiro.calcularTroco(45.0), 0.0001);
    }

    @Test
    void pagamentoCartaoDeveAprovarValoresPositivos() {
        EstrategiaPagamento cartao = new PagamentoCartao("1234");
        assertTrue(cartao.pagar(30.0));
        assertFalse(cartao.pagar(0.0));
        assertEquals("Cartao terminado em 1234", cartao.getDescricao());
    }

    @Test
    void pagamentoPixDeveAprovarValoresPositivos() {
        EstrategiaPagamento pix = new PagamentoPix();
        assertTrue(pix.pagar(10.0));
        assertFalse(pix.pagar(-1.0));
        assertEquals("Pix", pix.getDescricao());
    }

    @Test
    void caixaSemFormaDePagamentoDeveLancarExcecao() {
        Caixa caixa = new Caixa();
        assertEquals("Nenhuma", caixa.getFormaDePagamentoAtual());
        assertThrows(IllegalStateException.class, () -> caixa.finalizarCompra(10.0));
    }

    @Test
    void caixaDeveDelegarParaAEstrategiaDefinida() {
        Caixa caixa = new Caixa();
        caixa.definirFormaDePagamento(new PagamentoPix());

        assertEquals("Pix", caixa.getFormaDePagamentoAtual());
        assertTrue(caixa.finalizarCompra(15.0));
    }

    @Test
    void trocarDeEstrategiaEmTempoDeExecucaoDeveFuncionar() {
        Caixa caixa = new Caixa();
        caixa.definirFormaDePagamento(new PagamentoDinheiro(5.0));
        assertFalse(caixa.finalizarCompra(20.0));

        caixa.definirFormaDePagamento(new PagamentoPix());
        assertTrue(caixa.finalizarCompra(20.0));
    }
}
