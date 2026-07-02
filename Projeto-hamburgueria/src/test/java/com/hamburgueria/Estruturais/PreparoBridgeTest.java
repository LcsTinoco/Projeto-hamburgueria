package com.hamburgueria.Estruturais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PreparoBridgeTest {

    @Test
    void preparoHamburguerNaGrelha() {
        Preparo preparo = new PreparoHamburguer(new Grelha());
        assertEquals("Hamburguer: disco de carne grelhado na chama", preparo.preparar());
    }

    @Test
    void preparoHamburguerNaChapa() {
        Preparo preparo = new PreparoHamburguer(new ChapaEletrica());
        assertEquals("Hamburguer: disco de carne selado na chapa eletrica", preparo.preparar());
    }

    @Test
    void preparoBatataNaFritadeira() {
        Preparo preparo = new PreparoBatata(new Fritadeira());
        assertEquals("Batata: porcao de batatas fritado em oleo quente", preparo.preparar());
    }

    @Test
    void abstracaoDeveSerIndependenteDaImplementacaoDeCoccao() {
        Preparo naFritadeira = new PreparoBatata(new Fritadeira());
        Preparo naGrelha = new PreparoBatata(new Grelha());

        assertNotEquals(naFritadeira.preparar(), naGrelha.preparar());
    }
}
