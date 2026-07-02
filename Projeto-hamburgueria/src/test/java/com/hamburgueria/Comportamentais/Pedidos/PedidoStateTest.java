package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PedidoStateTest {

    private Pedido novoPedido() {
        return new Pedido(new Cliente("Joao", "9999-0000"));
    }

    @Test
    void pedidoDeveIniciarComoRecebido() {
        assertEquals("RECEBIDO", novoPedido().getStatus());
    }

    @Test
    void pedidoDeveSeguirFluxoCompletoDeEstados() {
        Pedido pedido = novoPedido();

        pedido.avancarEstado();
        assertEquals("EM_PREPARO", pedido.getStatus());

        pedido.avancarEstado();
        assertEquals("PRONTO", pedido.getStatus());

        pedido.avancarEstado();
        assertEquals("ENTREGUE", pedido.getStatus());
    }

    @Test
    void pedidoEntregueNaoPodeAvancar() {
        Pedido pedido = novoPedido();
        pedido.avancarEstado();
        pedido.avancarEstado();
        pedido.avancarEstado();

        assertEquals("ENTREGUE", pedido.getStatus());
        assertThrows(IllegalStateException.class, pedido::avancarEstado);
    }

    @Test
    void pedidoRecebidoPodeSerCancelado() {
        Pedido pedido = novoPedido();
        pedido.cancelar();
        assertEquals("CANCELADO", pedido.getStatus());
    }

    @Test
    void pedidoCanceladoNaoPodeAvancar() {
        Pedido pedido = novoPedido();
        pedido.cancelar();

        assertThrows(IllegalStateException.class, pedido::avancarEstado);
    }

    @Test
    void pedidoEmPreparoNaoPodeMaisSerCancelado() {
        Pedido pedido = novoPedido();
        pedido.avancarEstado(); 

        assertThrows(IllegalStateException.class, pedido::cancelar);
    }

    @Test
    void pedidoProntoNaoPodeMaisSerCancelado() {
        Pedido pedido = novoPedido();
        pedido.avancarEstado(); 
        pedido.avancarEstado(); 

        assertThrows(IllegalStateException.class, pedido::cancelar);
    }

    @Test
    void pedidoEntregueNaoPodeMaisSerCancelado() {
        Pedido pedido = novoPedido();
        pedido.avancarEstado();
        pedido.avancarEstado();
        pedido.avancarEstado(); 

        assertThrows(IllegalStateException.class, pedido::cancelar);
    }
}
