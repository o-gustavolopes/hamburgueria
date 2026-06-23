package com.projeto.burger.pedido;

import com.projeto.burger.dominio.ItemPedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoMemento {

    private final List<ItemPedido> itensSalvos;

    public PedidoMemento(List<ItemPedido> itens) {
        this.itensSalvos = new ArrayList<>(itens);
    }

    public List<ItemPedido> getItensSalvos() {
        return new ArrayList<>(itensSalvos);
    }
}
