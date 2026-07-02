package com.hamburgueria.model;

import com.hamburgueria.Comportamentais.Pedidos.PedidoMemento;
import com.hamburgueria.Comportamentais.Pedidos.OuvintePedido;
import com.hamburgueria.Comportamentais.Pedidos.EstadoPedido;
import com.hamburgueria.Comportamentais.Pedidos.PedidoRecebido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Pedido {

    private static int proximoId = 1;

    private final int id;
    private final Cliente cliente;
    private final List<ItemLinha> itens = new ArrayList<>();
    private final List<OuvintePedido> observadores = new ArrayList<>();
    private EstadoPedido estado;
    private double desconto = 0.0;

    public Pedido(Cliente cliente) {
        this.id = proximoId++;
        this.cliente = cliente;
        this.estado = new PedidoRecebido();
    }


    public void adicionarItem(ItemLinha item) {
        itens.add(item);
    }

    public boolean removerItem(ItemLinha item) {
        return itens.remove(item);
    }

    public List<ItemLinha> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public double calcularSubtotal() {
        return itens.stream().mapToDouble(ItemLinha::getPreco).sum();
    }

    public double calcularTotal() {
        double total = calcularSubtotal() - desconto;
        return Math.max(total, 0.0);
    }

    public void aplicarDesconto(double valor) {
        this.desconto += valor;
    }

    public double getDesconto() {
        return desconto;
    }


    public void avancarEstado() {
        estado.avancar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public void mudarEstado(EstadoPedido novoEstado) {
        this.estado = novoEstado;
        notificarObservadores();
    }

    public String getStatus() {
        return estado.getNome();
    }


    public void adicionarObservador(OuvintePedido observador) {
        observadores.add(observador);
    }

    public void removerObservador(OuvintePedido observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores() {
        for (OuvintePedido o : observadores) {
            o.atualizar(this, estado.getNome());
        }
    }


    public PedidoMemento criarMemento() {
        return new PedidoMemento(itens);
    }

    public void restaurar(PedidoMemento memento) {
        itens.clear();
        itens.addAll(memento.getItensSalvos());
    }


    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return "Pedido #" + id + " [" + cliente.getNome() + "] - status=" + getStatus()
                + " - total=R$ " + String.format("%.2f", calcularTotal());
    }
}
