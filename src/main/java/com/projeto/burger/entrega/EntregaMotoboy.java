package com.projeto.burger.entrega;

public class EntregaMotoboy implements FormaEntrega {

    @Override
    public String entregar() {
        return "entregue por motoboy no endereço do cliente";
    }
}
