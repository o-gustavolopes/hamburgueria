package com.projeto.burger.dominio;

import com.projeto.burger.relatorio.VisitanteItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Combo implements ItemPedido {

    private final String nome;
    private final List<ItemPedido> itens = new ArrayList<>();

    public Combo(String nome) {
        this.nome = nome;
    }

    public Combo adicionar(ItemPedido item) {
        itens.add(item);
        return this;
    }

    public String getNome() {
        return nome;
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public double getPreco() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String getDescricao() {
        String filhos = itens.stream()
                .map(ItemPedido::getDescricao)
                .collect(Collectors.joining(", "));
        return nome + " (" + filhos + ")";
    }

    @Override
    public void aceitar(VisitanteItem visitante) {
        visitante.visitarCombo(this);
    }
}
