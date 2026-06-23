package com.projeto.burger.preco;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.config.ConfiguracaoLoja;
import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StrategyPrecoTest {

    private Pedido pedidoDe40() {
        Pedido pedido = new Pedido(new Cliente("Fábio", "4444-0000"));
        pedido.adicionarItem(new Lanche("X-Tudo", 25.0));
        pedido.adicionarItem(new Lanche("X-Burger", 15.0));
        return pedido;
    }

    @Test
    @DisplayName("PrecoNormal cobra o total cheio")
    void precoNormalCobraTotal() {
        assertEquals(40.0, pedidoDe40().calcularTotal(new PrecoNormal()), 0.001);
    }

    @Test
    @DisplayName("PrecoHappyHour custa menos que PrecoNormal (desconto do Singleton)")
    void happyHourCustaMenos() {
        ConfiguracaoLoja.getInstancia().setPercentualDescontoHappyHour(0.15);
        Pedido pedido = pedidoDe40();

        double normal = pedido.calcularTotal(new PrecoNormal());
        double happy = pedido.calcularTotal(new PrecoHappyHour());

        assertTrue(happy < normal, "happy=" + happy + " normal=" + normal);
        assertEquals(34.0, happy, 0.001);
    }

    @Test
    @DisplayName("PrecoComCupom aplica desconto quando a regra do cupom é satisfeita")
    void cupomAplicaQuandoRegraVerdadeira() {
        Cliente cliente = new Cliente("Gabi", "3333-0000");
        cliente.setPrimeiraCompra(true);
        Pedido pedido = new Pedido(cliente);
        pedido.adicionarItem(new Lanche("X-Tudo", 25.0));
        pedido.adicionarItem(new Lanche("X-Burger", 15.0));

        ExpressaoCupom regra = new E(new ValorMaiorQue(30.0), new PrimeiraCompra());
        double total = pedido.calcularTotal(new PrecoComCupom(regra, 0.10));

        assertEquals(36.0, total, 0.001);
    }

    @Test
    @DisplayName("PrecoComCupom cobra cheio quando a regra não é satisfeita")
    void cupomNaoAplicaQuandoRegraFalsa() {
        Cliente cliente = new Cliente("Hugo", "2222-0000");
        Pedido pedido = new Pedido(cliente);
        pedido.adicionarItem(new Lanche("X-Salada", 18.0));

        ExpressaoCupom regra = new E(new ValorMaiorQue(30.0), new PrimeiraCompra());
        double total = pedido.calcularTotal(new PrecoComCupom(regra, 0.10));

        assertEquals(18.0, total, 0.001);
    }
}
