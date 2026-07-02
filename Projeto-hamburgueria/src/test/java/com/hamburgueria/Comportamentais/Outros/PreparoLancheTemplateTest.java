package com.hamburgueria.Comportamentais.Outros;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class PreparoLancheTemplateTest {

    @Test
    void preparoXBurguerParaViagemDeveIncluirTodasAsEtapas() {
        List<String> etapas = new PreparoXBurguer().preparar();

        assertEquals(
                List.of("Pao tostado", "Carne grelhada", "Montado: pao + carne + queijo",
                        "Lanche embalado para viagem"),
                etapas);
    }

    @Test
    void preparoXSaladaDeveSeguirOMesmoEsqueletoComPassosProprios() {
        List<String> etapas = new PreparoXSalada().preparar();

        assertEquals(
                List.of("Pao tostado", "Carne grelhada",
                        "Montado: pao + carne + queijo + alface + tomate",
                        "Lanche embalado para viagem"),
                etapas);
    }

    @Test
    void preparoParaConsumoLocalNaoDeveEmbalarOLanche() {
        List<String> etapas = new PreparoLancheConsumoLocal().preparar();

        assertEquals(
                List.of("Pao tostado", "Carne grelhada", "Montado: pao + carne + queijo"),
                etapas);
        assertFalse(etapas.contains("Lanche embalado para viagem"));
    }

    @Test
    void chamarPrepararNovamenteDeveReiniciarAsEtapas() {
        PreparoXBurguer preparo = new PreparoXBurguer();
        preparo.preparar();
        List<String> segundaExecucao = preparo.preparar();

        assertEquals(4, segundaExecucao.size());
    }
}
