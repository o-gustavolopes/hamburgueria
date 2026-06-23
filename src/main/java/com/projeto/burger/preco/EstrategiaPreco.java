package com.projeto.burger.preco;

import com.projeto.burger.dominio.Pedido;

public interface EstrategiaPreco {

    double calcular(Pedido pedido);
}
