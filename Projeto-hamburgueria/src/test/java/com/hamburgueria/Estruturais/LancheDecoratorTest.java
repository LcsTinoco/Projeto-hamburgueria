package com.hamburgueria.Estruturais;

import com.hamburgueria.Criacionais.Lanche;
import com.hamburgueria.Criacionais.XBurguer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class LancheDecoratorTest {

    @Test
    void comBaconDeveAdicionarPrecoEDescricao() {
        Lanche lanche = new ComBacon(new XBurguer());

        assertEquals(23.0, lanche.getPreco(), 0.0001); 
        assertEquals("X-Burguer (pao, carne, queijo) + bacon extra", lanche.getDescricao());
    }

    @Test
    void comOvoDeveAdicionarPrecoEDescricao() {
        Lanche lanche = new ComOvo(new XBurguer());

        assertEquals(21.0, lanche.getPreco(), 0.0001); 
        assertEquals("X-Burguer (pao, carne, queijo) + ovo", lanche.getDescricao());
    }

    @Test
    void comQueijoExtraDeveAdicionarPrecoEDescricao() {
        Lanche lanche = new ComQueijoExtra(new XBurguer());

        assertEquals(22.0, lanche.getPreco(), 0.0001); 
        assertEquals("X-Burguer (pao, carne, queijo) + queijo extra", lanche.getDescricao());
    }

    @Test
    void decoradoresDevemSerEmpilhaveisEmQualquerOrdem() {
        Lanche lanche = new ComQueijoExtra(new ComOvo(new ComBacon(new XBurguer())));

        assertEquals(30.0, lanche.getPreco(), 0.0001);
        assertEquals(
                "X-Burguer (pao, carne, queijo) + bacon extra + ovo + queijo extra",
                lanche.getDescricao());
    }
}
