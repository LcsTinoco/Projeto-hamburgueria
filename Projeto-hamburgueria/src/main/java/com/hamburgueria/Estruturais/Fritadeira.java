package com.hamburgueria.Estruturais;

public class Fritadeira implements Coccao {
    @Override
    public String cozinhar(String item) {
        return item + " fritado em oleo quente";
    }
}
