package com.projeto.burger.preco;

public class Atendente extends AprovadorDesconto {

    private static final double LIMITE = 5.0;

    @Override
    public String aprovar(double percentualDesconto) {
        if (percentualDesconto <= LIMITE) {
            return "Atendente";
        }
        return encaminhar(percentualDesconto);
    }
}
