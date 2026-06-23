package com.projeto.burger.cardapio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Lanche;

public class FabricaComboInfantil implements FabricaCombo {

    @Override
    public Lanche criarLanche() {
        return new Lanche("Hambúrguer Kids", 12.0);
    }

    @Override
    public Bebida criarBebida() {
        return new Bebida("Suco de uva", 5.0);
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new Acompanhamento("Batata pequena", 6.0);
    }
}
