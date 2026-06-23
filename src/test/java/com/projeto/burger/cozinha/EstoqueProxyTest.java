package com.projeto.burger.cozinha;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EstoqueProxyTest {

    @Test
    @DisplayName("Segunda consulta ao mesmo item usa o cache, sem chamar o estoque real")
    void cacheiaConsultaRepetida() {
        EstoqueReal real = new EstoqueReal();
        IEstoque proxy = new EstoqueProxy(real);

        assertTrue(proxy.temDisponibilidade("X-Bacon"));
        assertTrue(proxy.temDisponibilidade("X-Bacon"));

        assertEquals(1, real.getConsultas());
    }

    @Test
    @DisplayName("Itens diferentes consultam o estoque real uma vez cada")
    void itensDiferentesConsultamUmaVezCada() {
        EstoqueReal real = new EstoqueReal();
        IEstoque proxy = new EstoqueProxy(real);

        proxy.temDisponibilidade("X-Bacon");
        proxy.temDisponibilidade("Refrigerante");

        assertEquals(2, real.getConsultas());
    }

    @Test
    @DisplayName("Item esgotado é reportado como indisponível")
    void itemEsgotadoIndisponivel() {
        IEstoque proxy = new EstoqueProxy(new EstoqueReal());
        assertFalse(proxy.temDisponibilidade("Picles esgotado"));
    }
}
