package com.projeto.burger.cardapio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Combo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FabricaComboTest {

    @Test
    @DisplayName("Fábrica gourmet produz itens da linha gourmet")
    void gourmetProduzLinhaGourmet() {
        FabricaCombo gourmet = new FabricaComboGourmet();

        assertTrue(gourmet.criarLanche().getNome().contains("Gourmet"));
        assertTrue(gourmet.criarBebida().getNome().contains("artesanal"));

        assertTrue(gourmet.criarLanche().getPreco()
                > new FabricaComboInfantil().criarLanche().getPreco());
    }

    @Test
    @DisplayName("Combo montado pela fábrica soma o preço dos três itens")
    void totalDoComboBate() {
        FabricaCombo gourmet = new FabricaComboGourmet();
        Combo combo = gourmet.montarCombo("Combo Gourmet");

        assertEquals(61.0, combo.getPreco(), 0.001);
        assertEquals(3, combo.getItens().size());
    }

    @Test
    @DisplayName("Fábrica infantil produz a família coerente infantil")
    void infantilProduzLinhaInfantil() {
        FabricaCombo infantil = new FabricaComboInfantil();
        Combo combo = infantil.montarCombo("Combo Kids");

        assertEquals(23.0, combo.getPreco(), 0.001);
    }
}
