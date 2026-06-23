package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public interface EstadoPedido {

    void avancar(Pedido pedido);

    String getNome();
}
