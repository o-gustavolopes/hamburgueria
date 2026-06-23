package com.projeto.burger.pagamento;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PagamentoPixAdapterTest {

    @Test
    @DisplayName("Pagar via adapter aciona a API externa e traduz APROVADO -> true")
    void pagamentoAprovado() {
        GatewayPixExterno gateway = new GatewayPixExterno();
        IPagamento pagamento = new PagamentoPixAdapter(gateway, "chave@pix.com");

        boolean aprovado = pagamento.pagar(40.0);

        assertTrue(gateway.isCobrancaAcionada(), "API externa deveria ter sido chamada");
        assertTrue(aprovado);
    }

    @Test
    @DisplayName("Valor inválido é traduzido para false")
    void pagamentoRecusado() {
        IPagamento pagamento = new PagamentoPixAdapter(new GatewayPixExterno(), "chave@pix.com");

        assertFalse(pagamento.pagar(0.0));
    }
}
