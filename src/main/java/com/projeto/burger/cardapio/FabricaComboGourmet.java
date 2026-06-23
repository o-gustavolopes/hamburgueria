package com.projeto.burger.cardapio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Lanche;

public class FabricaComboGourmet implements FabricaCombo {

    @Override
    public Lanche criarLanche() {
        return new Lanche("Burger Angus Gourmet", 32.0);
    }

    @Override
    public Bebida criarBebida() {
        return new Bebida("Cerveja artesanal", 15.0);
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new Acompanhamento("Batata rústica gourmet", 14.0);
    }
}
