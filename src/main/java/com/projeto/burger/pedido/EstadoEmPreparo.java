package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public class EstadoEmPreparo implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.definirEstado(new EstadoPronto());
    }

    @Override
    public String getNome() {
        return "EmPreparo";
    }
}
