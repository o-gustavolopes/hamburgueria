package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public class EstadoEntregue implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        throw new IllegalStateException(
                "Pedido já foi entregue; não há próxima etapa.");
    }

    @Override
    public String getNome() {
        return "Entregue";
    }
}
