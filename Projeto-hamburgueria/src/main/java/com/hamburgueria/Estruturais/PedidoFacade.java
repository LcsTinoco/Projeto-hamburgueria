package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Pedidos.DescontoClienteVip;
import com.hamburgueria.Comportamentais.Pedidos.DescontoPadrao;
import com.hamburgueria.Comportamentais.Pedidos.DescontoPedidoGrande;
import com.hamburgueria.Comportamentais.Pedidos.ManipuladorDesconto;
import com.hamburgueria.model.Cliente;
import com.hamburgueria.model.ItemLinha;
import com.hamburgueria.model.Pedido;
import com.hamburgueria.Criacionais.Estoque;
import com.hamburgueria.Comportamentais.Pedidos.EstrategiaPagamento;


public class PedidoFacade {

    private final Estoque estoque = Estoque.getInstance();
    private final ManipuladorDesconto cadeiaDeDescontos;

    public PedidoFacade() {
        ManipuladorDesconto vip = new DescontoClienteVip();
        ManipuladorDesconto pedidoGrande = new DescontoPedidoGrande();
        ManipuladorDesconto padrao = new DescontoPadrao();
        vip.definirProximo(pedidoGrande).definirProximo(padrao);
        this.cadeiaDeDescontos = vip;
    }

    public Pedido abrirNovoPedido(Cliente cliente) {
        return new Pedido(cliente);
    }

    public void adicionarItem(Pedido pedido, String nomeIngrediente, double preco, int quantidadeNoEstoque) {
        if (!estoque.possuiDisponivel(nomeIngrediente, quantidadeNoEstoque)) {
            throw new IllegalStateException("Estoque insuficiente para: " + nomeIngrediente);
        }
        estoque.removerItem(nomeIngrediente, quantidadeNoEstoque);
        pedido.adicionarItem(new ItemLinha(nomeIngrediente, preco));
    }

    public boolean finalizarPedido(Pedido pedido, EstrategiaPagamento estrategiaPagamento) {
        cadeiaDeDescontos.processar(pedido);
        double total = pedido.calcularTotal();

        boolean pagamentoAprovado = estrategiaPagamento.pagar(total);
        if (pagamentoAprovado) {
            pedido.avancarEstado();
        }
        return pagamentoAprovado;
    }
}
