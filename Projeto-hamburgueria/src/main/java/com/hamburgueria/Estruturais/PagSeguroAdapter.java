package com.hamburgueria.Estruturais;

public class PagSeguroAdapter implements ProcessadorPagamento {

    private final PagSeguroGatewayLegado gatewayLegado;

    public PagSeguroAdapter(PagSeguroGatewayLegado gatewayLegado) {
        this.gatewayLegado = gatewayLegado;
    }

    @Override
    public boolean processarPagamento(double valorEmReais) {
        int valorEmCentavos = (int) Math.round(valorEmReais * 100);
        int codigoDeStatus = gatewayLegado.efetuarCobranca(valorEmCentavos);
        return codigoDeStatus == 200;
    }
}
