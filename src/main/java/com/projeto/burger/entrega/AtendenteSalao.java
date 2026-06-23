package com.projeto.burger.entrega;

import com.projeto.burger.dominio.Pedido;

public class AtendenteSalao {

    private final CentralPedidos central;

    public AtendenteSalao(CentralPedidos central) {
        this.central = central;
    }

    public void registrarPedido(Pedido pedido) {
        central.distribuirPedido(pedido);
    }
}
