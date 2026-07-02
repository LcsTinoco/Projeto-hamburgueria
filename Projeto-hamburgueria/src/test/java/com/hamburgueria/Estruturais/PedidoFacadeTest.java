package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Pedidos.EstrategiaPagamento;
import com.hamburgueria.Comportamentais.Pedidos.PagamentoDinheiro;
import com.hamburgueria.Comportamentais.Pedidos.PagamentoPix;
import com.hamburgueria.Criacionais.Estoque;
import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PedidoFacadeTest {

    private final PedidoFacade facade = new PedidoFacade();

    @BeforeEach
    void prepararEstoque() {
        Estoque estoque = Estoque.getInstance();
        estoque.reiniciar();
        estoque.adicionarItem("Pao", 100);
        estoque.adicionarItem("Carne", 100);
        estoque.adicionarItem("Queijo", 100);
    }

    @Test
    void abrirNovoPedidoDeveIniciarComStatusRecebido() {
        Pedido pedido = facade.abrirNovoPedido(new Cliente("Joao", "9999-0000"));
        assertEquals("RECEBIDO", pedido.getStatus());
    }

    @Test
    void adicionarItemDeveDebitarEstoqueEAdicionarAoPedido() {
        Pedido pedido = facade.abrirNovoPedido(new Cliente("Joao", "9999-0000"));

        facade.adicionarItem(pedido, "Pao", 8.0, 1);

        assertEquals(1, pedido.getItens().size());
        assertEquals(99, Estoque.getInstance().consultarQuantidade("Pao"));
    }

    @Test
    void adicionarItemComEstoqueInsuficienteDeveLancarExcecao() {
        Pedido pedido = facade.abrirNovoPedido(new Cliente("Joao", "9999-0000"));

        assertThrows(IllegalStateException.class,
                () -> facade.adicionarItem(pedido, "Pao", 8.0, 1000));
        assertTrue(pedido.getItens().isEmpty());
    }

    @Test
    void finalizarPedidoComPagamentoAprovadoDeveAvancarEstado() {
        Pedido pedido = facade.abrirNovoPedido(new Cliente("Joao", "9999-0000"));
        facade.adicionarItem(pedido, "Pao", 8.0, 1);
        facade.adicionarItem(pedido, "Carne", 12.0, 1);

        EstrategiaPagamento pix = new PagamentoPix();
        boolean aprovado = facade.finalizarPedido(pedido, pix);

        assertTrue(aprovado);
        assertEquals("EM_PREPARO", pedido.getStatus());
    }

    @Test
    void finalizarPedidoComPagamentoRecusadoNaoDeveAvancarEstado() {
        Pedido pedido = facade.abrirNovoPedido(new Cliente("Joao", "9999-0000"));
        facade.adicionarItem(pedido, "Pao", 50.0, 1);

        EstrategiaPagamento dinheiroInsuficiente = new PagamentoDinheiro(10.0);
        boolean aprovado = facade.finalizarPedido(pedido, dinheiroInsuficiente);

        assertFalse(aprovado);
        assertEquals("RECEBIDO", pedido.getStatus());
    }

    @Test
    void clienteVipDeveReceberDescontoDe10PorCento() {
        Cliente vip = new Cliente("Maria", "8888-0000", true);
        Pedido pedido = facade.abrirNovoPedido(vip);
        facade.adicionarItem(pedido, "Pao", 20.0, 1);

        facade.finalizarPedido(pedido, new PagamentoPix());

        assertEquals(2.0, pedido.getDesconto(), 0.0001); 
        assertEquals(18.0, pedido.calcularTotal(), 0.0001);
    }

    @Test
    void pedidoGrandeSemSerVipDeveReceberDescontoDe5PorCento() {
        Cliente cliente = new Cliente("Joao", "9999-0000", false);
        Pedido pedido = facade.abrirNovoPedido(cliente);
        facade.adicionarItem(pedido, "Pao", 60.0, 1);
        facade.adicionarItem(pedido, "Carne", 60.0, 1);

        facade.finalizarPedido(pedido, new PagamentoPix());

        assertEquals(6.0, pedido.getDesconto(), 0.0001);
        assertEquals(114.0, pedido.calcularTotal(), 0.0001);
    }

    @Test
    void pedidoPequenoSemSerVipNaoDeveReceberDesconto() {
        Cliente cliente = new Cliente("Joao", "9999-0000", false);
        Pedido pedido = facade.abrirNovoPedido(cliente);
        facade.adicionarItem(pedido, "Pao", 8.0, 1);

        facade.finalizarPedido(pedido, new PagamentoPix());

        assertEquals(0.0, pedido.getDesconto(), 0.0001);
        assertEquals(8.0, pedido.calcularTotal(), 0.0001);
    }
}
