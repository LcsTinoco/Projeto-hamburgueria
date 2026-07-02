package com.hamburgueria.Comportamentais.Outros;

import com.hamburgueria.Estruturais.Combo;
import com.hamburgueria.Estruturais.ItemSimples;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class VisitanteItemTest {

    @Test
    void visitanteGeradorReciboDeveListarItemSimples() {
        ItemSimples item = new ItemSimples("X-Burguer", 18.0, 550);
        VisitanteGeradorRecibo visitante = new VisitanteGeradorRecibo();

        item.aceitar(visitante);

        String recibo = visitante.getRecibo();
        assertTrue(recibo.contains("X-Burguer"));
        assertTrue(recibo.contains("18,00") || recibo.contains("18.00"));
    }

    @Test
    void visitanteGeradorReciboDeveListarComboEIncluirPrefixo() {
        Combo combo = new Combo("Combo Duo", 0.0)
                .adicionarItem(new ItemSimples("X-Burguer", 18.0))
                .adicionarItem(new ItemSimples("Batata Frita", 12.0));
        VisitanteGeradorRecibo visitante = new VisitanteGeradorRecibo();

        combo.aceitar(visitante);

        String recibo = visitante.getRecibo();
        assertTrue(recibo.contains("[Combo]"));
        assertTrue(recibo.contains("X-Burguer"));
        assertTrue(recibo.contains("Batata Frita"));
    }

    @Test
    void visitanteCalculoCaloriasDeveSomarApenasItensSimples() {
        ItemSimples burguer = new ItemSimples("X-Burguer", 18.0, 550);
        ItemSimples batata = new ItemSimples("Batata Frita", 12.0, 400);
        Combo combo = new Combo("Combo Duo", 0.0).adicionarItem(burguer).adicionarItem(batata);

        VisitanteCalculoCalorias visitante = new VisitanteCalculoCalorias();
        combo.aceitar(visitante);

        assertEquals(950, visitante.getTotalCalorias());
    }

    @Test
    void mesmaEstruturaDeObjetosPodeSerVisitadaPorDiferentesVisitantes() {
        ItemSimples item = new ItemSimples("X-Salada", 21.0, 600);

        VisitanteCalculoCalorias calorias = new VisitanteCalculoCalorias();
        VisitanteGeradorRecibo recibo = new VisitanteGeradorRecibo();

        item.aceitar(calorias);
        item.aceitar(recibo);

        assertEquals(600, calorias.getTotalCalorias());
        assertTrue(recibo.getRecibo().contains("X-Salada"));
    }
}
