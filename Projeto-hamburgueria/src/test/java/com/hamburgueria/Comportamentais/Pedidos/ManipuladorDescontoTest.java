package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.ItemLinha;
import com.hamburgueria.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ManipuladorDescontoTest {

    private ManipuladorDesconto montarCadeia() {
        ManipuladorDesconto vip = new DescontoClienteVip();
        ManipuladorDesconto pedidoGrande = new DescontoPedidoGrande();
        ManipuladorDesconto padrao = new DescontoPadrao();
        vip.definirProximo(pedidoGrande).definirProximo(padrao);
        return vip;
    }

    @Test
    void clienteVipDeveReceberDescontoIndependenteDoValor() {
        Pedido pedido = new Pedido(new Cliente("Maria", "111", true));
        pedido.adicionarItem(new ItemLinha("Lanche", 20.0));

        montarCadeia().processar(pedido);

        assertEquals(2.0, pedido.getDesconto(), 0.0001); 
    }

    @Test
    void pedidoGrandeSemSerVipDeveReceberDescontoDeCincoPorCento() {
        Pedido pedido = new Pedido(new Cliente("Joao", "222", false));
        pedido.adicionarItem(new ItemLinha("Lanche", 150.0));

        montarCadeia().processar(pedido);

        assertEquals(7.5, pedido.getDesconto(), 0.0001); 
    }

    @Test
    void pedidoPequenoSemSerVipCaiNoDescontoPadraoSemReducao() {
        Pedido pedido = new Pedido(new Cliente("Joao", "222", false));
        pedido.adicionarItem(new ItemLinha("Lanche", 30.0));

        montarCadeia().processar(pedido);

        assertEquals(0.0, pedido.getDesconto(), 0.0001);
    }

    @Test
    void cadeiaDeveParaAssimQueUmManipuladorTratarOPedido() {
        Pedido pedido = new Pedido(new Cliente("Maria", "111", true));
        pedido.adicionarItem(new ItemLinha("Lanche", 200.0));

        montarCadeia().processar(pedido);

        assertEquals(20.0, pedido.getDesconto(), 0.0001); 
    }

    @Test
    void definirProximoDeveRetornarOProximoManipuladorParaEncadeamentoFluente() {
        ManipuladorDesconto vip = new DescontoClienteVip();
        ManipuladorDesconto grande = new DescontoPedidoGrande();

        ManipuladorDesconto retorno = vip.definirProximo(grande);

        assertSame(grande, retorno);
    }
}
