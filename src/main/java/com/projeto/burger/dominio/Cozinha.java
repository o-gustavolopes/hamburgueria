package com.projeto.burger.dominio;

public class Cozinha {

    private final String nome;

    public Cozinha(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void preparar(Pedido pedido) {
        if (pedido == null || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Não há itens para preparar.");
        }
        pedido.avancar();
        pedido.avancar();
    }
}
