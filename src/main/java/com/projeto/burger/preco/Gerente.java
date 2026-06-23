package com.projeto.burger.preco;

public class Gerente extends AprovadorDesconto {

    private static final double LIMITE = 20.0;

    @Override
    public String aprovar(double percentualDesconto) {
        if (percentualDesconto <= LIMITE) {
            return "Gerente";
        }
        return encaminhar(percentualDesconto);
    }
}
