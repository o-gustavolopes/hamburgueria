package com.projeto.burger.cozinha;

public class EstoqueReal implements IEstoque {

    private int consultas;

    @Override
    public boolean temDisponibilidade(String item) {
        consultas++;

        return !item.toLowerCase().contains("esgotado");
    }

    public int getConsultas() {
        return consultas;
    }
}
