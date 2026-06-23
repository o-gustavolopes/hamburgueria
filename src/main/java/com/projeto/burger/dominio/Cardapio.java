package com.projeto.burger.dominio;

import com.projeto.burger.cardapio.IteradorCardapio;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cardapio {

    private final List<ItemPedido> itens = new ArrayList<>();

    public void adicionar(ItemPedido item) {
        itens.add(item);
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public int quantidade() {
        return itens.size();
    }

    public IteradorCardapio criarIterator() {
        return new IteradorCardapio() {
            private int cursor;

            @Override
            public boolean temProximo() {
                return cursor < itens.size();
            }

            @Override
            public ItemPedido proximo() {
                return itens.get(cursor++);
            }
        };
    }
}
