package com.projeto.burger.cozinha;

import com.projeto.burger.dominio.Cozinha;
import com.projeto.burger.dominio.Pedido;
import com.projeto.burger.pedido.EstadoPedido;

public class PrepararLancheCommand implements ComandoCozinha {

    private final Cozinha cozinha;
    private final Pedido pedido;
    private EstadoPedido estadoAnterior;

    public PrepararLancheCommand(Cozinha cozinha, Pedido pedido) {
        this.cozinha = cozinha;
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        this.estadoAnterior = pedido.getEstado();
        cozinha.preparar(pedido);
    }

    @Override
    public void desfazer() {
        if (estadoAnterior != null) {
            pedido.definirEstado(estadoAnterior);
        }
    }
}
