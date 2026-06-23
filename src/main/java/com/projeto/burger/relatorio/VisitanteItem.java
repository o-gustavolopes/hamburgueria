package com.projeto.burger.relatorio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Combo;
import com.projeto.burger.dominio.Lanche;

public interface VisitanteItem {

    void visitarLanche(Lanche lanche);

    void visitarBebida(Bebida bebida);

    void visitarAcompanhamento(Acompanhamento acompanhamento);

    void visitarCombo(Combo combo);
}
