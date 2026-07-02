package com.hamburgueria.Estruturais;


public class PainelGerencialReal implements PainelGerencial {

    @Override
    public String verRelatorioFinanceiro() {
        return "Faturamento do mes: R$ 87.450,00 | Lucro liquido: R$ 21.230,00";
    }
}
