package com.projeto.burger.cozinha;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Cozinha;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import com.projeto.burger.pagamento.GatewayPixExterno;
import com.projeto.burger.pagamento.IPagamento;
import com.projeto.burger.pagamento.PagamentoPixAdapter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AtendimentoFacadeTest {

    private AtendimentoFacade facade(IPagamento pagamento) {
        return new AtendimentoFacade(
                new EstoqueProxy(new EstoqueReal()),
                pagamento,
                new Cozinha("Cozinha 1"),
                new FilaCozinha());
    }

    private Pedido pedidoComItens() {
        Pedido pedido = new Pedido(new Cliente("Joana", "0000-1111"));
        pedido.adicionarItem(new Lanche("X-Bacon", 20.0));
        return pedido;
    }

    @Test
    @DisplayName("realizarPedido retorna sucesso e deixa o pedido preparado")
    void realizarPedidoComSucesso() {
        AtendimentoFacade facade = facade(
                new PagamentoPixAdapter(new GatewayPixExterno(), "chave@pix.com"));
        Pedido pedido = pedidoComItens();

        boolean sucesso = facade.realizarPedido(pedido);

        assertTrue(sucesso);
        assertEquals("Pronto", pedido.getStatus());
    }

    @Test
    @DisplayName("Pagamento recusado faz o pedido falhar e não preparar")
    void pagamentoRecusadoFalha() {

        IPagamento sempreRecusa = valor -> false;
        AtendimentoFacade facade = facade(sempreRecusa);
        Pedido pedido = pedidoComItens();

        boolean sucesso = facade.realizarPedido(pedido);

        assertFalse(sucesso);
        assertEquals("Recebido", pedido.getStatus());
    }

    @Test
    @DisplayName("Item sem estoque faz o pedido falhar")
    void semEstoqueFalha() {
        AtendimentoFacade facade = facade(
                new PagamentoPixAdapter(new GatewayPixExterno(), "chave@pix.com"));
        Pedido pedido = new Pedido(new Cliente("Joana", "0000-1111"));
        pedido.adicionarItem(new Lanche("Picles esgotado", 3.0));

        assertFalse(facade.realizarPedido(pedido));
        assertEquals("Recebido", pedido.getStatus());
    }
}
