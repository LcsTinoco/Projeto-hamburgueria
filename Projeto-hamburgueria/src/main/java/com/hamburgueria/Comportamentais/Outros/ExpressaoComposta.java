package com.hamburgueria.Comportamentais.Outros;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class ExpressaoComposta implements ExpressaoPedido {

    private final List<ExpressaoPedido> partes = new ArrayList<>();

    public void adicionar(ExpressaoPedido parte) {
        partes.add(parte);
    }

    @Override
    public double interpretar() {
        return partes.stream().mapToDouble(ExpressaoPedido::interpretar).sum();
    }

    @Override
    public String descrever() {
        return partes.stream().map(ExpressaoPedido::descrever).collect(Collectors.joining(" + "));
    }

    public int quantidadeDeIngredientes() {
        return partes.size();
    }
}
