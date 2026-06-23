package com.projeto.burger.dominio;

import com.projeto.burger.relatorio.VisitanteItem;

public class Acompanhamento implements ItemPedido {

    private final String nome;
    private final double preco;

    public Acompanhamento(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public String getDescricao() {
        return nome;
    }

    @Override
    public void aceitar(VisitanteItem visitante) {
        visitante.visitarAcompanhamento(this);
    }
}
