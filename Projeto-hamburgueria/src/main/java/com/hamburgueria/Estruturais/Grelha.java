package com.hamburgueria.Estruturais;

public class Grelha implements Coccao {
    @Override
    public String cozinhar(String item) {
        return item + " grelhado na chama";
    }
}
