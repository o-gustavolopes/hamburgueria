package com.projeto.burger.relatorio;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Combo;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class VisitorTest {

    private Pedido pedidoVariado() {
        Pedido pedido = new Pedido(new Cliente("Lia", "1234-5678"));
        pedido.adicionarItem(new Lanche("X-Bacon", 20.0));
        pedido.adicionarItem(new Bebida("Refrigerante", 6.0));
        pedido.adicionarItem(new Combo("Combo")
                .adicionar(new Lanche("X-Salada", 18.0))
                .adicionar(new Acompanhamento("Batata", 9.0)));
        return pedido;
    }

    @Test
    @DisplayName("VisitorCalorias soma as calorias de todos os itens (combo incluso)")
    void somaCalorias() {
        VisitorCalorias visitor = new VisitorCalorias();
        pedidoVariado().aceitar(visitor);

        assertEquals(1700, visitor.getTotalCalorias());
    }

    @Test
    @DisplayName("VisitorTotalFiscal calcula imposto sobre o total dos itens")
    void calculaImposto() {
        VisitorTotalFiscal visitor = new VisitorTotalFiscal();
        pedidoVariado().aceitar(visitor);

        assertEquals(53.0, visitor.getBase(), 0.001);
        assertEquals(5.3, visitor.getImposto(), 0.001);
    }
}
