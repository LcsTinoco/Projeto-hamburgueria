package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.ItemLinha;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ComandoPedidoTest {

    private Pedido novoPedido() {
        return new Pedido(new Cliente("Joao", "9999-0000"));
    }

    @Test
    void comandoAdicionarItemDeveAdicionarItemAoExecutar() {
        Pedido pedido = novoPedido();
        ItemLinha item = new ItemLinha("X-Burguer", 18.0);
        ComandoPedido comando = new ComandoAdicionarItem(pedido, item);

        comando.executar();

        assertEquals(1, pedido.getItens().size());
        assertTrue(pedido.getItens().contains(item));
    }

    @Test
    void comandoAdicionarItemDeveRemoverItemAoDesfazer() {
        Pedido pedido = novoPedido();
        ItemLinha item = new ItemLinha("X-Burguer", 18.0);
        ComandoPedido comando = new ComandoAdicionarItem(pedido, item);

        comando.executar();
        comando.desfazer();

        assertTrue(pedido.getItens().isEmpty());
    }

    @Test
    void comandoAvancarEstadoDeveAlterarOEstadoDoPedido() {
        Pedido pedido = novoPedido();
        ComandoPedido comando = new ComandoAvancarEstado(pedido);

        comando.executar();

        assertEquals("EM_PREPARO", pedido.getStatus());
    }

    @Test
    void comandoAvancarEstadoNaoPodeSerDesfeito() {
        Pedido pedido = novoPedido();
        ComandoPedido comando = new ComandoAvancarEstado(pedido);
        comando.executar();

        assertThrows(UnsupportedOperationException.class, comando::desfazer);
    }

    @Test
    void historicoDeComandosDeveExecutarERegistrarComandos() {
        Pedido pedido = novoPedido();
        HistoricoComandos historico = new HistoricoComandos();
        ItemLinha item = new ItemLinha("X-Burguer", 18.0);

        historico.executar(new ComandoAdicionarItem(pedido, item));

        assertEquals(1, historico.quantidadeDeComandosExecutados());
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void historicoDeveDesfazerOUltimoComandoExecutado() {
        Pedido pedido = novoPedido();
        HistoricoComandos historico = new HistoricoComandos();
        ItemLinha item1 = new ItemLinha("X-Burguer", 18.0);
        ItemLinha item2 = new ItemLinha("Batata Frita", 12.0);

        historico.executar(new ComandoAdicionarItem(pedido, item1));
        historico.executar(new ComandoAdicionarItem(pedido, item2));

        historico.desfazerUltimo();

        assertEquals(1, pedido.getItens().size());
        assertTrue(pedido.getItens().contains(item1));
        assertFalse(pedido.getItens().contains(item2));
    }

    @Test
    void desfazerSemComandosExecutadosDeveLancarExcecao() {
        HistoricoComandos historico = new HistoricoComandos();
        assertThrows(IllegalStateException.class, historico::desfazerUltimo);
    }
}
