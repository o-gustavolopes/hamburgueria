package com.projeto.burger.entrega;

public class EntregaRetirada implements FormaEntrega {

    @Override
    public String entregar() {
        return "retirado pelo cliente no balcão";
    }
}
