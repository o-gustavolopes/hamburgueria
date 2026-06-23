package com.projeto.burger.entrega;

import com.projeto.burger.dominio.Pedido;

public class CentralPedidos {

    private EquipeCozinha cozinha;
    private Entregador entregador;

    public void registrarCozinha(EquipeCozinha cozinha) {
        this.cozinha = cozinha;
    }

    public void registrarEntregador(Entregador entregador) {
        this.entregador = entregador;
    }

    public void distribuirPedido(Pedido pedido) {
        String cliente = pedido.getCliente().getNome();
        if (cozinha != null) {
            cozinha.receber("Preparar pedido de " + cliente);
        }
        if (entregador != null) {
            entregador.receber("Aguardar para entregar o pedido de " + cliente);
        }
    }
}
