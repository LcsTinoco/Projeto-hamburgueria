package com.hamburgueria.Estruturais;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class FabricaDeIngredientesTest {

    @Test
    void deveReutilizarInstanciaParaMesmoIngrediente() {
        FabricaDeIngredientes fabrica = new FabricaDeIngredientes();

        IngredienteFlyweight a = fabrica.obterIngrediente("Queijo", 110, 3.0);
        IngredienteFlyweight b = fabrica.obterIngrediente("Queijo", 110, 3.0);

        assertSame(a, b);
        assertEquals(1, fabrica.getTotalDeObjetosCriados());
    }

    @Test
    void deveSerCaseInsensitiveAoReutilizarIngrediente() {
        FabricaDeIngredientes fabrica = new FabricaDeIngredientes();

        IngredienteFlyweight a = fabrica.obterIngrediente("bacon", 150, 5.0);
        IngredienteFlyweight b = fabrica.obterIngrediente("BACON", 150, 5.0);

        assertSame(a, b);
        assertEquals(1, fabrica.getQuantidadeDeTiposDistintos());
    }

    @Test
    void deveCriarNovaInstanciaParaIngredientesDiferentes() {
        FabricaDeIngredientes fabrica = new FabricaDeIngredientes();

        fabrica.obterIngrediente("Queijo", 110, 3.0);
        fabrica.obterIngrediente("Bacon", 150, 5.0);
        fabrica.obterIngrediente("Ovo", 90, 3.0);

        assertEquals(3, fabrica.getTotalDeObjetosCriados());
        assertEquals(3, fabrica.getQuantidadeDeTiposDistintos());
    }

    @Test
    void ingredienteFlyweightDeveExporSeusDados() {
        IngredienteFlyweight ingrediente = new IngredienteFlyweight("Queijo", 110, 3.0);

        assertEquals("Queijo", ingrediente.getNome());
        assertEquals(110, ingrediente.getCalorias());
        assertEquals(3.0, ingrediente.getPrecoUnitario(), 0.0001);
    }
}
