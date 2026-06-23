package com.projeto.burger.dominio;

import com.projeto.burger.relatorio.VisitanteItem;

public interface ItemPedido {

    double getPreco();

    String getDescricao();

    void aceitar(VisitanteItem visitante);
}
