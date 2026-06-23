package com.projeto.burger.preco;

import com.projeto.burger.dominio.Pedido;

public class PrecoComCupom implements EstrategiaPreco {

    private final ExpressaoCupom regra;
    private final double percentualDesconto;

    public PrecoComCupom(ExpressaoCupom regra, double percentualDesconto) {
        this.regra = regra;
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double calcular(Pedido pedido) {
        ContextoCupom contexto = new ContextoCupom(
                pedido.getTotal(),
                pedido.getCliente().isPrimeiraCompra());

        if (regra.interpretar(contexto)) {
            return pedido.getTotal() * (1 - percentualDesconto);
        }
        return pedido.getTotal();
    }
}
