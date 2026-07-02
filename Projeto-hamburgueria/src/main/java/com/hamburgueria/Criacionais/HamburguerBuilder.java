package com.hamburgueria.Criacionais;

import java.util.ArrayList;
import java.util.List;


public class HamburguerBuilder {

    private String pao;
    private String carne;
    private String queijo;
    private String pontoDaCarne = "ao ponto";
    private final List<String> extras = new ArrayList<>();

    public static HamburguerBuilder novo() {
        return new HamburguerBuilder();
    }

    public HamburguerBuilder comPao(String pao) {
        this.pao = pao;
        return this;
    }

    public HamburguerBuilder comCarne(String carne) {
        this.carne = carne;
        return this;
    }

    public HamburguerBuilder comPontoDaCarne(String ponto) {
        this.pontoDaCarne = ponto;
        return this;
    }

    public HamburguerBuilder comQueijo(String queijo) {
        this.queijo = queijo;
        return this;
    }

    public HamburguerBuilder adicionarExtra(String extra) {
        this.extras.add(extra);
        return this;
    }

    public Hamburguer build() {
        if (pao == null) {
            throw new IllegalStateException("Todo hamburguer precisa de pao.");
        }
        return new Hamburguer(pao, carne, queijo, extras, pontoDaCarne);
    }
}
