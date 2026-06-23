package com.projeto.burger.preco;

public class E implements ExpressaoCupom {

    private final ExpressaoCupom esquerda;
    private final ExpressaoCupom direita;

    public E(ExpressaoCupom esquerda, ExpressaoCupom direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(ContextoCupom contexto) {
        return esquerda.interpretar(contexto) && direita.interpretar(contexto);
    }
}
