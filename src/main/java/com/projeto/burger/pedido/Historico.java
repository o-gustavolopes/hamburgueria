package com.projeto.burger.pedido;

import java.util.ArrayDeque;
import java.util.Deque;

public class Historico {

    private final Deque<PedidoMemento> pilha = new ArrayDeque<>();

    public void salvar(PedidoMemento memento) {
        pilha.push(memento);
    }

    public PedidoMemento desfazer() {
        return pilha.isEmpty() ? null : pilha.pop();
    }

    public boolean vazio() {
        return pilha.isEmpty();
    }
}
