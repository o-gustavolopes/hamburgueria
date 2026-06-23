package com.projeto.burger.dominio;

public class ComCheddar extends AdicionalLanche {

    private static final double PRECO_CHEDDAR = 3.5;

    public ComCheddar(Lanche lanche) {
        super(lanche);
    }

    @Override
    public double getPreco() {
        return lanche.getPreco() + PRECO_CHEDDAR;
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + Cheddar";
    }
}
