package com.projeto.burger.preco;

import com.projeto.burger.config.ConfiguracaoLoja;
import com.projeto.burger.dominio.Pedido;

public class PrecoHappyHour implements EstrategiaPreco {

    @Override
    public double calcular(Pedido pedido) {
        double desconto = ConfiguracaoLoja.getInstancia().getPercentualDescontoHappyHour();
        return pedido.getTotal() * (1 - desconto);
    }
}
