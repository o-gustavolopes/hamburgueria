package com.projeto.burger.preco;

public class ValorMaiorQue implements ExpressaoCupom {

    private final double limite;

    public ValorMaiorQue(double limite) {
        this.limite = limite;
    }

    @Override
    public boolean interpretar(ContextoCupom contexto) {
        return contexto.getValorPedido() > limite;
    }
}
