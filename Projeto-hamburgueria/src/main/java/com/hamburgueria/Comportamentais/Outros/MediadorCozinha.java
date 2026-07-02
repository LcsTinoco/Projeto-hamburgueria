package com.hamburgueria.Comportamentais.Outros;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class MediadorCozinha implements Mediador {

    private final EstacaoGrelha grelha = new EstacaoGrelha(this);
    private final EstacaoMontagem montagem = new EstacaoMontagem(this);
    private final EstacaoEmbalagem embalagem = new EstacaoEmbalagem(this);
    private final List<String> logDeEventos = new ArrayList<>();

    public void iniciarPreparoDoPedido() {
        grelha.grelharCarne();
    }

    @Override
    public void notificar(String evento, Object origem) {
        logDeEventos.add(evento);
        switch (evento) {
            case "GRELHA_PRONTA":
                montagem.montarLanche();
                break;
            case "MONTAGEM_PRONTA":
                embalagem.embalar();
                break;
            case "EMBALAGEM_PRONTA":
                break;
            default:
                throw new IllegalArgumentException("Evento desconhecido: " + evento);
        }
    }

    public List<String> getLogDeEventos() {
        return Collections.unmodifiableList(logDeEventos);
    }

    public boolean pedidoFoiEmbalado() {
        return embalagem.isPedidoEmbalado();
    }
}
