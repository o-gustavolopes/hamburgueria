package com.projeto.burger.entrega;

public abstract class CanalPedido {

    protected final FormaEntrega formaEntrega;

    protected CanalPedido(FormaEntrega formaEntrega) {
        this.formaEntrega = formaEntrega;
    }

    public abstract String processar();
}
