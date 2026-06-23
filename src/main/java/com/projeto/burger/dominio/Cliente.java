package com.projeto.burger.dominio;

public class Cliente {

    private final String nome;
    private final String telefone;
    private boolean primeiraCompra;
    private Pedido pedidoFavorito;

    public Cliente(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public boolean isPrimeiraCompra() {
        return primeiraCompra;
    }

    public void setPrimeiraCompra(boolean primeiraCompra) {
        this.primeiraCompra = primeiraCompra;
    }

    public Pedido getPedidoFavorito() {
        return pedidoFavorito;
    }

    public void setPedidoFavorito(Pedido pedidoFavorito) {
        this.pedidoFavorito = pedidoFavorito;
    }
}
