package com.hamburgueria.Comportamentais.Pedidos;

public class PagamentoCartao implements EstrategiaPagamento {

    private final String numeroCartaoMascarado;

    public PagamentoCartao(String numeroCartaoMascarado) {
        this.numeroCartaoMascarado = numeroCartaoMascarado;
    }

    @Override
    public boolean pagar(double valor) {
        return valor > 0; 
    }

    @Override
    public String getDescricao() {
        return "Cartao terminado em " + numeroCartaoMascarado;
    }
}
