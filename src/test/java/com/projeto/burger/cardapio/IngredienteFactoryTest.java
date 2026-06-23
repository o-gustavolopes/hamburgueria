package com.projeto.burger.cardapio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IngredienteFactoryTest {

    @Test
    @DisplayName("Pedir o mesmo ingrediente retorna a MESMA instância")
    void mesmoIngredienteMesmaInstancia() {
        IngredienteFactory factory = new IngredienteFactory();

        Ingrediente a = factory.obter("Alface");
        Ingrediente b = factory.obter("Alface");

        assertSame(a, b);
        assertEquals(1, factory.quantidadeCriada());
    }

    @Test
    @DisplayName("Ingredientes diferentes são instâncias distintas")
    void ingredientesDiferentesInstanciasDistintas() {
        IngredienteFactory factory = new IngredienteFactory();

        Ingrediente alface = factory.obter("Alface");
        Ingrediente tomate = factory.obter("Tomate");

        assertNotSame(alface, tomate);
        assertEquals(2, factory.quantidadeCriada());
    }
}
