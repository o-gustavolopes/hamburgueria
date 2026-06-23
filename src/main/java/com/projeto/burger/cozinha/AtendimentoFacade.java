package com.projeto.burger.cozinha;

import com.projeto.burger.dominio.Cozinha;
import com.projeto.burger.dominio.ItemPedido;
import com.projeto.burger.dominio.Pedido;
import com.projeto.burger.pagamento.IPagamento;

public class AtendimentoFacade {

    private final IEstoque estoque;
    private final IPagamento pagamento;
    private final Cozinha cozinha;
    private final FilaCozinha fila;

    public AtendimentoFacade(IEstoque estoque, IPagamento pagamento,
                             Cozinha cozinha, FilaCozinha fila) {
        this.estoque = estoque;
        this.pagamento = pagamento;
        this.cozinha = cozinha;
        this.fila = fila;
    }

    public boolean realizarPedido(Pedido pedido) {
        for (ItemPedido item : pedido.getItens()) {
            if (!estoque.temDisponibilidade(item.getDescricao())) {
                return false;
            }
        }

        if (!pagamento.pagar(pedido.getTotal())) {
            return false;
        }

        fila.enfileirar(new PrepararLancheCommand(cozinha, pedido));
        fila.processar();
        return true;
    }
}
