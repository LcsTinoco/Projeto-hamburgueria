package com.hamburgueria.Comportamentais.Outros;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class MediadorCozinhaTest {

    @Test
    void iniciarPreparoDeveDispararSequenciaCompletaDeEventos() {
        MediadorCozinha mediador = new MediadorCozinha();

        mediador.iniciarPreparoDoPedido();

        assertEquals(
                List.of("GRELHA_PRONTA", "MONTAGEM_PRONTA", "EMBALAGEM_PRONTA"),
                mediador.getLogDeEventos());
        assertTrue(mediador.pedidoFoiEmbalado());
    }

    @Test
    void estacoesNaoDevemSeConhecerDiretamente() {
        MediadorCozinha mediador = new MediadorCozinha();

        assertTrue(mediador.getLogDeEventos().isEmpty());
        assertFalse(mediador.pedidoFoiEmbalado());
    }

    @Test
    void notificarComEventoDesconhecidoDeveLancarExcecao() {
        MediadorCozinha mediador = new MediadorCozinha();
        assertThrows(IllegalArgumentException.class, () -> mediador.notificar("EVENTO_INVALIDO", mediador));
    }
}
