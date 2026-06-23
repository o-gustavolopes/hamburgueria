package com.projeto.burger.cozinha;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PreparoLancheTest {

    @Test
    @DisplayName("A sequência de passos (pão, grelhar, finalizar) é fixa")
    void sequenciaFixa() {
        List<String> etapas = new PreparoXBacon().preparar();

        assertEquals(3, etapas.size());
        assertEquals("Montar o pão", etapas.get(0));
        assertEquals("Embalar para entrega", etapas.get(2));
    }

    @Test
    @DisplayName("Passos invariáveis são iguais entre subclasses; grelhar difere")
    void grelharDifere() {
        List<String> bacon = new PreparoXBacon().preparar();
        List<String> veggie = new PreparoXVeggie().preparar();

        assertEquals(bacon.get(0), veggie.get(0));
        assertEquals(bacon.get(2), veggie.get(2));

        assertNotEquals(bacon.get(1), veggie.get(1));
        assertEquals("Grelhar carne bovina e bacon", bacon.get(1));
        assertEquals("Grelhar hambúrguer de grão-de-bico", veggie.get(1));
    }
}
