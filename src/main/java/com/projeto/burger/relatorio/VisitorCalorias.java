package com.projeto.burger.relatorio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Combo;
import com.projeto.burger.dominio.ItemPedido;
import com.projeto.burger.dominio.Lanche;

public class VisitorCalorias implements VisitanteItem {

    private static final int CALORIAS_LANCHE = 600;
    private static final int CALORIAS_BEBIDA = 150;
    private static final int CALORIAS_ACOMPANHAMENTO = 350;

    private int totalCalorias;

    @Override
    public void visitarLanche(Lanche lanche) {
        totalCalorias += CALORIAS_LANCHE;
    }

    @Override
    public void visitarBebida(Bebida bebida) {
        totalCalorias += CALORIAS_BEBIDA;
    }

    @Override
    public void visitarAcompanhamento(Acompanhamento acompanhamento) {
        totalCalorias += CALORIAS_ACOMPANHAMENTO;
    }

    @Override
    public void visitarCombo(Combo combo) {
        for (ItemPedido item : combo.getItens()) {
            item.aceitar(this);
        }
    }

    public int getTotalCalorias() {
        return totalCalorias;
    }
}
