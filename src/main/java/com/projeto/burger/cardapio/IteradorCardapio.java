package com.projeto.burger.cardapio;

import com.projeto.burger.dominio.ItemPedido;

public interface IteradorCardapio {

    boolean temProximo();

    ItemPedido proximo();
}
