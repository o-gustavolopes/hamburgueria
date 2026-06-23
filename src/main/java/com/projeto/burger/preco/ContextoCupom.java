package com.projeto.burger.preco;

public class ContextoCupom {

    private final double valorPedido;
    private final boolean primeiraCompra;

    public ContextoCupom(double valorPedido, boolean primeiraCompra) {
        this.valorPedido = valorPedido;
        this.primeiraCompra = primeiraCompra;
    }

    public double getValorPedido() {
        return valorPedido;
    }

    public boolean isPrimeiraCompra() {
        return primeiraCompra;
    }
}
