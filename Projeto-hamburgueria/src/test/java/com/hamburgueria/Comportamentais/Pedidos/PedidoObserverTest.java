package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PedidoObserverTest {

    private Pedido novoPedido() {
        return new Pedido(new Cliente("Joao", "9999-0000"));
    }

    @Test
    void clienteObserverDeveReceberMensagemACadaMudancaDeEstado() {
        Pedido pedido = novoPedido();
        ClienteObserver cliente = new ClienteObserver("Joao");
        pedido.adicionarObservador(cliente);

        pedido.avancarEstado(); 
        pedido.avancarEstado(); 

        assertEquals(2, cliente.getMensagensRecebidas().size());
        assertTrue(cliente.getMensagensRecebidas().get(0).contains("EM_PREPARO"));
        assertTrue(cliente.getMensagensRecebidas().get(1).contains("PRONTO"));
    }

    @Test
    void cozinhaObserverDeveSerNotificadaQuandoPedidoEntraEmPreparo() {
        Pedido pedido = novoPedido();
        CozinhaObserver cozinha = new CozinhaObserver();
        pedido.adicionarObservador(cozinha);

        pedido.avancarEstado(); 

        assertEquals(1, cozinha.getFilaDeAvisos().size());
    }

    @Test
    void cozinhaObserverNaoDeveReagirAOutrosEstados() {
        Pedido pedido = novoPedido();
        CozinhaObserver cozinha = new CozinhaObserver();
        pedido.adicionarObservador(cozinha);

        pedido.avancarEstado(); 
        pedido.avancarEstado(); 
        pedido.avancarEstado(); 

        assertEquals(1, cozinha.getFilaDeAvisos().size());
    }

    @Test
    void entregadorObserverDeveSerAcionadoApenasQuandoPedidoFicaPronto() {
        Pedido pedido = novoPedido();
        EntregadorObserver entregador = new EntregadorObserver();
        pedido.adicionarObservador(entregador);

        pedido.avancarEstado(); 
        assertTrue(entregador.getEntregasDespachadas().isEmpty());

        pedido.avancarEstado(); 
        assertEquals(1, entregador.getEntregasDespachadas().size());
    }

    @Test
    void removerObservadorDeveImpedirNovasNotificacoes() {
        Pedido pedido = novoPedido();
        ClienteObserver cliente = new ClienteObserver("Joao");
        pedido.adicionarObservador(cliente);

        pedido.avancarEstado(); 
        pedido.removerObservador(cliente);
        pedido.avancarEstado(); 

        assertEquals(1, cliente.getMensagensRecebidas().size());
    }

    @Test
    void multiplosObservadoresDevemSerNotificadosDeFormaIndependente() {
        Pedido pedido = novoPedido();
        ClienteObserver cliente = new ClienteObserver("Joao");
        CozinhaObserver cozinha = new CozinhaObserver();
        EntregadorObserver entregador = new EntregadorObserver();

        pedido.adicionarObservador(cliente);
        pedido.adicionarObservador(cozinha);
        pedido.adicionarObservador(entregador);

        pedido.avancarEstado(); 
        pedido.avancarEstado(); 

        assertEquals(2, cliente.getMensagensRecebidas().size());
        assertEquals(1, cozinha.getFilaDeAvisos().size());
        assertEquals(1, entregador.getEntregasDespachadas().size());
    }
}
