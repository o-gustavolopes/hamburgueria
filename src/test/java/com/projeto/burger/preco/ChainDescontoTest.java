package com.projeto.burger.preco;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ChainDescontoTest {

    private AprovadorDesconto cadeia;

    @BeforeEach
    void montarCadeia() {
        cadeia = new Atendente();
        cadeia.encadear(new Gerente()).encadear(new Dono());
    }

    @Test
    @DisplayName("Desconto de 3% é aprovado pelo Atendente")
    void atendenteAprova() {
        assertEquals("Atendente", cadeia.aprovar(3.0));
    }

    @Test
    @DisplayName("Desconto de 15% sobe para o Gerente")
    void gerenteAprova() {
        assertEquals("Gerente", cadeia.aprovar(15.0));
    }

    @Test
    @DisplayName("Desconto de 50% chega ao Dono")
    void donoAprova() {
        assertEquals("Dono", cadeia.aprovar(50.0));
    }

    @Test
    @DisplayName("No limite da alçada, o próprio elo aprova")
    void aprovaNoLimite() {
        assertEquals("Atendente", cadeia.aprovar(5.0));
        assertEquals("Gerente", cadeia.aprovar(20.0));
    }
}
