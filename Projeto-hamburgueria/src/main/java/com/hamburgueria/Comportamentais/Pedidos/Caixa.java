package com.hamburgueria.Comportamentais.Pedidos;


public class Caixa {

    private EstrategiaPagamento estrategia;

    public void definirFormaDePagamento(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public boolean finalizarCompra(double valor) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma forma de pagamento foi selecionada.");
        }
        return estrategia.pagar(valor);
    }

    public String getFormaDePagamentoAtual() {
        return estrategia == null ? "Nenhuma" : estrategia.getDescricao();
    }
}
