package com.hamburgueria.Estruturais;

public class PagSeguroGatewayLegado {

    public int efetuarCobranca(int valorEmCentavos) {
        if (valorEmCentavos <= 0) {
            return 400; 
        }
        return 200; 
    }
}
