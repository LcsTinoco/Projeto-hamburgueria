package com.hamburgueria.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PedidoTest {

    @Test
    void calcularSubtotalDeveSomarPrecoDosItens() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));
        pedido.adicionarItem(new ItemLinha("Batata Frita", 12.0));

        assertEquals(30.0, pedido.calcularSubtotal(), 0.0001);
    }

    @Test
    void calcularTotalDeveDescontarValorAplicado() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));
        pedido.aplicarDesconto(5.0);

        assertEquals(13.0, pedido.calcularTotal(), 0.0001);
    }

    @Test
    void calcularTotalNuncaDeveSerNegativo() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));
        pedido.aplicarDesconto(100.0);

        assertEquals(0.0, pedido.calcularTotal(), 0.0001);
    }

    @Test
    void aplicarDescontoDeveSerAcumulativo() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.aplicarDesconto(2.0);
        pedido.aplicarDesconto(3.0);

        assertEquals(5.0, pedido.getDesconto(), 0.0001);
    }

    @Test
    void removerItemDeveRetornarFalseSeItemNaoExisteNoPedido() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        ItemLinha itemNaoAdicionado = new ItemLinha("X-Burguer", 18.0);

        assertFalse(pedido.removerItem(itemNaoAdicionado));
    }

    @Test
    void cadaPedidoDeveReceberUmIdUnicoCrescente() {
        Pedido pedido1 = new Pedido(new Cliente("Joao", "9999-0000"));
        Pedido pedido2 = new Pedido(new Cliente("Maria", "8888-0000"));

        assertTrue(pedido2.getId() > pedido1.getId());
    }

    @Test
    void clienteVipDeveExporFlagVip() {
        Cliente vip = new Cliente("Maria", "8888-0000", true);
        Cliente comum = new Cliente("Joao", "9999-0000");

        assertTrue(vip.isVip());
        assertFalse(comum.isVip());
    }

    @Test
    void ingredienteDeveConsiderarIgualdadePorNomeCaseInsensitive() {
        Ingrediente a = new Ingrediente("Queijo", 3.0);
        Ingrediente b = new Ingrediente("QUEIJO", 5.0);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void ingredientesComNomesDiferentesNaoDevemSerIguais() {
        Ingrediente a = new Ingrediente("Queijo", 3.0);
        Ingrediente b = new Ingrediente("Bacon", 5.0);

        assertNotEquals(a, b);
    }
}
