package com.hamburgueria.Comportamentais.Pedidos;

import com.hamburgueria.model.Pedido;
import java.util.ArrayList;
import java.util.List;


public class ClienteObserver implements OuvintePedido {

    private final String nomeCliente;
    private final List<String> mensagensRecebidas = new ArrayList<>();

    public ClienteObserver(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    @Override
    public void atualizar(Pedido pedido, String novoEstado) {
        String mensagem = "Ola " + nomeCliente + "! Seu pedido #" + pedido.getId()
                + " mudou para o status: " + novoEstado;
        mensagensRecebidas.add(mensagem);
    }

    public List<String> getMensagensRecebidas() {
        return mensagensRecebidas;
    }
}
