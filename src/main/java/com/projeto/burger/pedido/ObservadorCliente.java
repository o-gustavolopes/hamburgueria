package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;

public class ObservadorCliente implements ObservadorPedido {

    private String ultimoStatus;
    private int notificacoesRecebidas;

    @Override
    public void atualizar(Pedido pedido) {
        this.ultimoStatus = pedido.getStatus();
        this.notificacoesRecebidas++;
    }

    public String getUltimoStatus() {
        return ultimoStatus;
    }

    public int getNotificacoesRecebidas() {
        return notificacoesRecebidas;
    }
}
