package com.hamburgueria.Estruturais;

public class PainelGerencialProxy implements PainelGerencial {

    private final String papelDoUsuario;
    private PainelGerencialReal painelReal;

    public PainelGerencialProxy(String papelDoUsuario) {
        this.papelDoUsuario = papelDoUsuario;
    }

    @Override
    public String verRelatorioFinanceiro() {
        if (!"GERENTE".equalsIgnoreCase(papelDoUsuario)) {
            throw new SecurityException("Acesso negado: somente o GERENTE pode ver o relatorio financeiro.");
        }
        if (painelReal == null) {
            painelReal = new PainelGerencialReal();
        }
        return painelReal.verRelatorioFinanceiro();
    }
}
