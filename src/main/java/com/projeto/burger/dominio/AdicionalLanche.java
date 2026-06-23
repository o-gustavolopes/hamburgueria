package com.projeto.burger.dominio;

public abstract class AdicionalLanche extends Lanche {

    protected final Lanche lanche;

    protected AdicionalLanche(Lanche lanche) {

        super(lanche.getNome(), lanche.getPreco());
        this.lanche = lanche;
    }

    @Override
    public abstract double getPreco();

    @Override
    public abstract String getDescricao();
}
