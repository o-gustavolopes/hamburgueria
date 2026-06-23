package com.projeto.burger.cozinha;

import com.projeto.burger.dominio.Pedido;

public class CancelarPedidoCommand implements ComandoCozinha {

    private final Pedido pedido;

    public CancelarPedidoCommand(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        pedido.setCancelado(true);
    }

    @Override
    public void desfazer() {
        pedido.setCancelado(false);
    }
}
