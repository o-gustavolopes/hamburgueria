package com.projeto.burger.entrega;

public class CanalDelivery extends CanalPedido {

    public CanalDelivery(FormaEntrega formaEntrega) {
        super(formaEntrega);
    }

    @Override
    public String processar() {
        return "Pedido via delivery, " + formaEntrega.entregar();
    }
}
