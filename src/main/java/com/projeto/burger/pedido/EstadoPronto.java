package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public class EstadoPronto implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.definirEstado(new EstadoEntregue());
    }

    @Override
    public String getNome() {
        return "Pronto";
    }
}
