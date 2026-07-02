package com.hamburgueria.Criacionais;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Hamburguer {

    private final String pao;
    private final String carne;
    private final String queijo;
    private final List<String> extras;
    private final String pontoDaCarne;

    Hamburguer(String pao, String carne, String queijo, List<String> extras, String pontoDaCarne) {
        this.pao = pao;
        this.carne = carne;
        this.queijo = queijo;
        this.extras = Collections.unmodifiableList(new ArrayList<>(extras));
        this.pontoDaCarne = pontoDaCarne;
    }

    public double calcularPreco() {
        double preco = 8.0; 
        if (carne != null) preco += 12.0;
        if (queijo != null) preco += 3.0;
        preco += extras.size() * 2.5;
        return preco;
    }

    public String getPao() {
        return pao;
    }

    public String getCarne() {
        return carne;
    }

    public String getQueijo() {
        return queijo;
    }

    public List<String> getExtras() {
        return extras;
    }

    public String getPontoDaCarne() {
        return pontoDaCarne;
    }

    @Override
    public String toString() {
        return "Hamburguer{pao=" + pao + ", carne=" + carne + " (" + pontoDaCarne + ")"
                + ", queijo=" + queijo + ", extras=" + extras
                + ", preco=R$" + String.format("%.2f", calcularPreco()) + "}";
    }
}
