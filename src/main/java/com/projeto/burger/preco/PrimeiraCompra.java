package com.projeto.burger.preco;

public class PrimeiraCompra implements ExpressaoCupom {

    @Override
    public boolean interpretar(ContextoCupom contexto) {
        return contexto.isPrimeiraCompra();
    }
}
