package com.hamburgueria.Criacionais;


public class Cozinheiro {

    public Hamburguer montarXBurguerClassico() {
        return HamburguerBuilder.novo()
                .comPao("Brioche")
                .comCarne("Bovina 150g")
                .comQueijo("Cheddar")
                .adicionarExtra("Alface")
                .adicionarExtra("Tomate")
                .build();
    }

    public Hamburguer montarVeggieDuploQueijo() {
        return HamburguerBuilder.novo()
                .comPao("Integral")
                .comCarne("Grao de bico")
                .comQueijo("Cheddar")
                .adicionarExtra("Queijo extra")
                .adicionarExtra("Rucula")
                .build();
    }
}
