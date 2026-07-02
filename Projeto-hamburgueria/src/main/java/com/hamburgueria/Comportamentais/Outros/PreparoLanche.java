package com.hamburgueria.Comportamentais.Outros;

import java.util.ArrayList;
import java.util.List;


public abstract class PreparoLanche {

    protected final List<String> etapasExecutadas = new ArrayList<>();

    public final List<String> preparar() {
        etapasExecutadas.clear();
        tostarPao();
        prepararProteina();
        montarLanche();
        if (precisaEmbalarParaViagem()) {
            embalar();
        }
        return etapasExecutadas;
    }

    protected void tostarPao() {
        etapasExecutadas.add("Pao tostado");
    }

    protected abstract void prepararProteina();

    protected abstract void montarLanche();

    protected boolean precisaEmbalarParaViagem() {
        return true;
    }

    protected void embalar() {
        etapasExecutadas.add("Lanche embalado para viagem");
    }
}
