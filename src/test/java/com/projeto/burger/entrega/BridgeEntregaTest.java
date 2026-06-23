package com.projeto.burger.entrega;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BridgeEntregaTest {

    @Test
    @DisplayName("Mesmo canal com formas de entrega diferentes se comporta distinto")
    void mesmoCanalFormasDiferentes() {
        CanalPedido motoboy = new CanalDelivery(new EntregaMotoboy());
        CanalPedido retirada = new CanalDelivery(new EntregaRetirada());

        assertNotEquals(motoboy.processar(), retirada.processar());
        assertTrue(motoboy.processar().contains("motoboy"));
        assertTrue(retirada.processar().contains("balcão"));
    }

    @Test
    @DisplayName("Mesma forma de entrega combina com canais diferentes")
    void mesmaFormaCanaisDiferentes() {
        FormaEntrega retirada = new EntregaRetirada();
        CanalPedido balcao = new CanalBalcao(retirada);
        CanalPedido delivery = new CanalDelivery(retirada);

        assertTrue(balcao.processar().contains("balcão"));
        assertTrue(delivery.processar().contains("delivery"));
        assertNotEquals(balcao.processar(), delivery.processar());
    }
}
