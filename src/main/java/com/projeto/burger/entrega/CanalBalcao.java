package com.projeto.burger.entrega;

public class CanalBalcao extends CanalPedido {

    public CanalBalcao(FormaEntrega formaEntrega) {
        super(formaEntrega);
    }

    @Override
    public String processar() {
        return "Pedido no balcão, " + formaEntrega.entregar();
    }
}
