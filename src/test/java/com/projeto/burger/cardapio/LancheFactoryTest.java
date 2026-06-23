package com.projeto.burger.cardapio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.projeto.burger.dominio.Lanche;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LancheFactoryTest {

    private final LancheFactory factory = new LancheFactory();

    @Test
    @DisplayName("Fábrica cria lanche com nome e preço corretos para o tipo")
    void criaLancheComNomeEPrecoCorretos() {
        Lanche xBacon = factory.criar(TipoLanche.X_BACON);

        assertEquals("X-Bacon", xBacon.getNome());
        assertEquals(20.0, xBacon.getPreco(), 0.001);
    }

    @Test
    @DisplayName("Tipos diferentes geram lanches diferentes")
    void tiposDiferentesGeramLanchesDiferentes() {
        Lanche burger = factory.criar(TipoLanche.X_BURGER);
        Lanche veggie = factory.criar(TipoLanche.X_VEGGIE);

        assertEquals("X-Burger", burger.getNome());
        assertEquals("X-Veggie", veggie.getNome());
    }

    @Test
    @DisplayName("Tipo nulo lança exceção")
    void tipoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> factory.criar(null));
    }
}
