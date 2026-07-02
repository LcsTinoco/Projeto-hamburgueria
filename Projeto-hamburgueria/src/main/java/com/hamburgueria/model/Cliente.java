package com.hamburgueria.model;


public class Cliente {

    private final String nome;
    private final String telefone;
    private final boolean vip;

    public Cliente(String nome, String telefone, boolean vip) {
        this.nome = nome;
        this.telefone = telefone;
        this.vip = vip;
    }

    public Cliente(String nome, String telefone) {
        this(nome, telefone, false);
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public boolean isVip() {
        return vip;
    }

    @Override
    public String toString() {
        return nome + (vip ? " [VIP]" : "");
    }
}
