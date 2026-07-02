package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.ItemLinha;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PedidoMementoTest {

    @Test
    void deveRestaurarPedidoParaEstadoSalvoAnteriormente() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));

        PedidoMemento memento = pedido.criarMemento();

        pedido.adicionarItem(new ItemLinha("Batata Frita", 12.0));
        assertEquals(2, pedido.getItens().size());

        pedido.restaurar(memento);

        assertEquals(1, pedido.getItens().size());
        assertEquals("X-Burguer", pedido.getItens().get(0).getDescricao());
    }

    @Test
    void mementoNaoDeveSerAfetadoPorMudancasPosteriroesNoPedido() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));

        PedidoMemento memento = pedido.criarMemento();
        pedido.adicionarItem(new ItemLinha("Batata Frita", 12.0));

        assertEquals(1, memento.getItensSalvos().size());
    }

    @Test
    void historicoPedidoDeveEmpilharEDesempilharSnapshots() {
        Pedido pedido = new Pedido(new Cliente("Joao", "9999-0000"));
        HistoricoPedido historico = new HistoricoPedido();

        pedido.adicionarItem(new ItemLinha("X-Burguer", 18.0));
        historico.salvar(pedido.criarMemento());

        pedido.adicionarItem(new ItemLinha("Batata Frita", 12.0));
        historico.salvar(pedido.criarMemento());

        assertEquals(2, historico.tamanho());

        PedidoMemento ultimo = historico.desfazer();
        assertEquals(2, ultimo.getItensSalvos().size());
        assertEquals(1, historico.tamanho());
    }

    @Test
    void desfazerSemHistoricoDeveLancarExcecao() {
        HistoricoPedido historico = new HistoricoPedido();
        assertFalse(historico.possuiHistorico());
        assertThrows(IllegalStateException.class, historico::desfazer);
    }
}
