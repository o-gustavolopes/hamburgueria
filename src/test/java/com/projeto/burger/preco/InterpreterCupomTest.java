package com.projeto.burger.preco;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InterpreterCupomTest {

    private final ExpressaoCupom regraE =
            new E(new ValorMaiorQue(30.0), new PrimeiraCompra());

    @Test
    @DisplayName("Regra E verdadeira quando ambas as condições valem")
    void regraEVerdadeira() {
        ContextoCupom contexto = new ContextoCupom(40.0, true);
        assertTrue(regraE.interpretar(contexto));
    }

    @Test
    @DisplayName("Regra E falsa quando uma das condições falha")
    void regraEFalsa() {
        assertFalse(regraE.interpretar(new ContextoCupom(40.0, false)));
        assertFalse(regraE.interpretar(new ContextoCupom(20.0, true)));
    }

    @Test
    @DisplayName("Regra OU verdadeira quando ao menos uma condição vale")
    void regraOuVerdadeira() {

        ExpressaoCupom regraOu = new Ou(new ValorMaiorQue(50.0), new PrimeiraCompra());

        assertTrue(regraOu.interpretar(new ContextoCupom(20.0, true)));
        assertTrue(regraOu.interpretar(new ContextoCupom(60.0, false)));
        assertFalse(regraOu.interpretar(new ContextoCupom(20.0, false)));
    }
}
