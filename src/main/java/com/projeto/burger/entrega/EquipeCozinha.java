package com.projeto.burger.entrega;

public class EquipeCozinha {

    private String ultimaMensagem;

    public void receber(String mensagem) {
        this.ultimaMensagem = mensagem;
    }

    public boolean foiAcionada() {
        return ultimaMensagem != null;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }
}
