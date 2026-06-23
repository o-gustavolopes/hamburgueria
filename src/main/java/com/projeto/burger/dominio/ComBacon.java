package com.projeto.burger.dominio;

public class ComBacon extends AdicionalLanche {

    private static final double PRECO_BACON = 4.0;

    public ComBacon(Lanche lanche) {
        super(lanche);
    }

    @Override
    public double getPreco() {
        return lanche.getPreco() + PRECO_BACON;
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + Bacon";
    }
}
