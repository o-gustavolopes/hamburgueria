package com.projeto.burger.relatorio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Combo;
import com.projeto.burger.dominio.ItemPedido;
import com.projeto.burger.dominio.Lanche;

public class VisitorTotalFiscal implements VisitanteItem {

    private static final double ALIQUOTA = 0.10;

    private double base;

    @Override
    public void visitarLanche(Lanche lanche) {
        base += lanche.getPreco();
    }

    @Override
    public void visitarBebida(Bebida bebida) {
        base += bebida.getPreco();
    }

    @Override
    public void visitarAcompanhamento(Acompanhamento acompanhamento) {
        base += acompanhamento.getPreco();
    }

    @Override
    public void visitarCombo(Combo combo) {
        for (ItemPedido item : combo.getItens()) {
            item.aceitar(this);
        }
    }

    public double getBase() {
        return base;
    }

    public double getImposto() {
        return base * ALIQUOTA;
    }
}
