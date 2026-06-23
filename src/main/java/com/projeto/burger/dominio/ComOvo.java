package com.projeto.burger.dominio;

public class ComOvo extends AdicionalLanche {

    private static final double PRECO_OVO = 2.5;

    public ComOvo(Lanche lanche) {
        super(lanche);
    }

    @Override
    public double getPreco() {
        return lanche.getPreco() + PRECO_OVO;
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + Ovo";
    }
}
