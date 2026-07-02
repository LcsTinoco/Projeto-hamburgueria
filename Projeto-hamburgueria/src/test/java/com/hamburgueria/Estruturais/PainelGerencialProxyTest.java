package com.hamburgueria.Estruturais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class PainelGerencialProxyTest {

    @Test
    void gerenteDeveConseguirVerRelatorioFinanceiro() {
        PainelGerencial painel = new PainelGerencialProxy("GERENTE");
        String relatorio = painel.verRelatorioFinanceiro();

        assertNotNull(relatorio);
        assertTrue(relatorio.contains("Faturamento"));
    }

    @Test
    void papelDeveSerCaseInsensitive() {
        PainelGerencial painel = new PainelGerencialProxy("gerente");
        assertDoesNotThrow(painel::verRelatorioFinanceiro);
    }

    @Test
    void usuarioSemPermissaoDeveSerBloqueado() {
        PainelGerencial painel = new PainelGerencialProxy("FUNCIONARIO");

        SecurityException ex = assertThrows(SecurityException.class, painel::verRelatorioFinanceiro);
        assertTrue(ex.getMessage().contains("Acesso negado"));
    }
}
