package com.hamburgueria.Comportamentais.Pedidos;

public class PagamentoDinheiro implements EstrategiaPagamento {

    private final double valorEntregueEmEspecie;

    public PagamentoDinheiro(double valorEntregueEmEspecie) {
        this.valorEntregueEmEspecie = valorEntregueEmEspecie;
    }

    @Override
    public boolean pagar(double valor) {
        return valorEntregueEmEspecie >= valor;
    }

    public double calcularTroco(double valor) {
        return Math.max(valorEntregueEmEspecie - valor, 0);
    }

    @Override
    public String getDescricao() {
        return "Dinheiro";
    }
}
