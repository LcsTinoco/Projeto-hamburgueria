package com.hamburgueria.Comportamentais.Outros;

public class PreparoXSalada extends PreparoLanche {

    @Override
    protected void prepararProteina() {
        etapasExecutadas.add("Carne grelhada");
    }

    @Override
    protected void montarLanche() {
        etapasExecutadas.add("Montado: pao + carne + queijo + alface + tomate");
    }
}
