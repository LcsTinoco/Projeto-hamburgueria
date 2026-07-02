package com.hamburgueria.Criacionais;

import java.util.ArrayList;
import java.util.List;


public class HamburguerTemplate implements HamburguerPrototype {

    private String nome;
    private String pao;
    private String carne;
    private List<String> extras;

    public HamburguerTemplate(String nome, String pao, String carne, List<String> extras) {
        this.nome = nome;
        this.pao = pao;
        this.carne = carne;
        this.extras = new ArrayList<>(extras);
    }

    @Override
    public HamburguerTemplate clonar() {
        return new HamburguerTemplate(this.nome, this.pao, this.carne, new ArrayList<>(this.extras));
    }

    public void adicionarExtra(String extra) {
        extras.add(extra);
    }

    public void renomear(String novoNome) {
        this.nome = novoNome;
    }

    public String getNome() {
        return nome;
    }

    public String getPao() {
        return pao;
    }

    public String getCarne() {
        return carne;
    }

    public List<String> getExtras() {
        return extras;
    }

    @Override
    public String toString() {
        return nome + " [" + pao + ", " + carne + ", extras=" + extras + "]";
    }
}
