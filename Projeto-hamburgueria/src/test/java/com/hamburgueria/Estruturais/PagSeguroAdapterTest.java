package com.hamburgueria.Estruturais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PagSeguroAdapterTest {

    private final ProcessadorPagamento adapter = new PagSeguroAdapter(new PagSeguroGatewayLegado());

    @Test
    void deveAprovarPagamentoComValorPositivo() {
        assertTrue(adapter.processarPagamento(45.90));
    }

    @Test
    void deveRecusarPagamentoComValorZero() {
        assertFalse(adapter.processarPagamento(0.0));
    }

    @Test
    void deveRecusarPagamentoComValorNegativo() {
        assertFalse(adapter.processarPagamento(-10.0));
    }

    @Test
    void deveConverterReaisParaCentavosCorretamente() {
        PagSeguroGatewayLegado gatewayLegado = new PagSeguroGatewayLegado();
        assertEquals(200, gatewayLegado.efetuarCobranca(4590));
        assertEquals(400, gatewayLegado.efetuarCobranca(0));
    }
}
