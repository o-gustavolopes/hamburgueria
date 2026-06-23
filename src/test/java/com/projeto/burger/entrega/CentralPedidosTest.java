package com.projeto.burger.entrega;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CentralPedidosTest {

    @Test
    @DisplayName("Atendente envia pedido pela central e aciona cozinha e entregador")
    void centralCoordenaParticipantes() {
        CentralPedidos central = new CentralPedidos();
        EquipeCozinha cozinha = new EquipeCozinha();
        Entregador entregador = new Entregador();
        central.registrarCozinha(cozinha);
        central.registrarEntregador(entregador);

        AtendenteSalao atendente = new AtendenteSalao(central);

        Pedido pedido = new Pedido(new Cliente("Marcos", "9876-5432"));
        pedido.adicionarItem(new Lanche("X-Tudo", 25.0));

        atendente.registrarPedido(pedido);

        assertTrue(cozinha.foiAcionada());
        assertTrue(entregador.foiAcionado());
        assertTrue(cozinha.getUltimaMensagem().contains("Marcos"));
        assertTrue(entregador.getUltimaMensagem().contains("Marcos"));
    }
}
