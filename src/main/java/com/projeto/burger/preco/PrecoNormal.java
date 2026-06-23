package com.projeto.burger.preco;

import com.projeto.burger.dominio.Pedido;

public class PrecoNormal implements EstrategiaPreco {

    @Override
    public double calcular(Pedido pedido) {
        return pedido.getTotal();
    }
}
