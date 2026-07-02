package com.hamburgueria.Estruturais;

import com.hamburgueria.Comportamentais.Outros.VisitanteCalculoCalorias;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ComboTest {

    @Test
    void itemSimplesDeveExporDescricaoPrecoECalorias() {
        ItemSimples item = new ItemSimples("X-Burguer", 18.0, 550);

        assertEquals("X-Burguer", item.getDescricao());
        assertEquals(18.0, item.getPreco(), 0.0001);
        assertEquals(550, item.getCalorias());
    }

    @Test
    void comboSemDescontoDevSomarPrecoDosItens() {
        Combo combo = new Combo("Combo Familia", 0.0)
                .adicionarItem(new ItemSimples("X-Burguer", 18.0))
                .adicionarItem(new ItemSimples("Batata Frita", 12.0))
                .adicionarItem(new ItemSimples("Coca-Cola", 6.0));

        assertEquals(36.0, combo.getPreco(), 0.0001);
        assertEquals(3, combo.getItens().size());
    }

    @Test
    void comboComDescontoDeveAplicarPercentualSobreOSubtotal() {
        Combo combo = new Combo("Combo Familia", 0.10)
                .adicionarItem(new ItemSimples("X-Burguer", 18.0))
                .adicionarItem(new ItemSimples("Batata Frita", 12.0));

        assertEquals(27.0, combo.getPreco(), 0.0001);
    }

    @Test
    void getDescricaoDeveIndicarQuantidadeDeItens() {
        Combo combo = new Combo("Combo Duo", 0.0)
                .adicionarItem(new ItemSimples("X-Burguer", 18.0))
                .adicionarItem(new ItemSimples("Suco", 8.0));

        assertEquals("Combo Duo (combo com 2 itens)", combo.getDescricao());
    }

    @Test
    void removerItemDeveExcluirItemDoCombo() {
        ItemSimples batata = new ItemSimples("Batata Frita", 12.0);
        Combo combo = new Combo("Combo", 0.0).adicionarItem(batata);

        combo.removerItem(batata);

        assertTrue(combo.getItens().isEmpty());
        assertEquals(0.0, combo.getPreco(), 0.0001);
    }

    @Test
    void combosPodemSerAninhados() {
        Combo comboInterno = new Combo("Duo", 0.0)
                .adicionarItem(new ItemSimples("Batata Frita", 12.0, 400))
                .adicionarItem(new ItemSimples("Coca-Cola", 6.0, 150));

        Combo comboExterno = new Combo("Refeicao Completa", 0.0)
                .adicionarItem(new ItemSimples("X-Burguer", 18.0, 550))
                .adicionarItem(comboInterno);

        assertEquals(36.0, comboExterno.getPreco(), 0.0001);

        VisitanteCalculoCalorias visitante = new VisitanteCalculoCalorias();
        comboExterno.aceitar(visitante);

        assertEquals(1100, visitante.getTotalCalorias());
    }
}
