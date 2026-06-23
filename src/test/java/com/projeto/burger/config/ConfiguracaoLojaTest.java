package com.projeto.burger.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ConfiguracaoLojaTest {

    @Test
    @DisplayName("getInstancia() retorna sempre o mesmo objeto")
    void instanciaUnica() {
        ConfiguracaoLoja a = ConfiguracaoLoja.getInstancia();
        ConfiguracaoLoja b = ConfiguracaoLoja.getInstancia();

        assertSame(a, b);
    }

    @Test
    @DisplayName("Alteração por uma referência aparece na outra")
    void estadoCompartilhado() {
        ConfiguracaoLoja.getInstancia().setNomeLoja("Burger Teste");

        assertEquals("Burger Teste", ConfiguracaoLoja.getInstancia().getNomeLoja());
    }
}
