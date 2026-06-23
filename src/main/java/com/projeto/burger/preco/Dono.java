package com.projeto.burger.preco;

public class Dono extends AprovadorDesconto {

    @Override
    public String aprovar(double percentualDesconto) {
        return "Dono";
    }
}
