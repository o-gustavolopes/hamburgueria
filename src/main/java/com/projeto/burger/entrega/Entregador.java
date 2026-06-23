package com.projeto.burger.entrega;

public class Entregador {

    private String ultimaMensagem;

    public void receber(String mensagem) {
        this.ultimaMensagem = mensagem;
    }

    public boolean foiAcionado() {
        return ultimaMensagem != null;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }
}
