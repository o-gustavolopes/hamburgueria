package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public class EstadoRecebido implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.definirEstado(new EstadoEmPreparo());
    }

    @Override
    public String getNome() {
        return "Recebido";
    }
}
