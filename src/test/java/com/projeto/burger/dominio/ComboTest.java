package com.projeto.burger.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ComboTest {

    @Test
    @DisplayName("Preço do combo = soma dos filhos")
    void precoDoComboSomaOsFilhos() {
        Combo combo = new Combo("Combo Clássico")
                .adicionar(new Lanche("X-Bacon", 20.0))
                .adicionar(new Bebida("Refrigerante", 6.0))
                .adicionar(new Acompanhamento("Batata", 9.0));

        assertEquals(35.0, combo.getPreco(), 0.001);
    }

    @Test
    @DisplayName("Combo aninhado soma o preço recursivamente")
    void comboAninhadoSomaCerto() {
        Combo sobremesa = new Combo("Combo Sobremesa")
                .adicionar(new Acompanhamento("Sorvete", 8.0))
                .adicionar(new Bebida("Café", 5.0));

        Combo principal = new Combo("Combo Família")
                .adicionar(new Lanche("X-Tudo", 25.0))
                .adicionar(sobremesa);

        assertEquals(38.0, principal.getPreco(), 0.001);
    }

    @Test
    @DisplayName("Pedido trata combo e item simples de forma uniforme")
    void pedidoTrataComboComoItemSimples() {
        Pedido pedido = new Pedido(new Cliente("Ana", "9999-0000"));
        pedido.adicionarItem(new Bebida("Suco", 7.0));
        pedido.adicionarItem(new Combo("Combo Duplo")
                .adicionar(new Lanche("X-Salada", 18.0))
                .adicionar(new Acompanhamento("Onion Rings", 10.0)));

        assertEquals(35.0, pedido.getTotal(), 0.001);
    }

    @Test
    @DisplayName("Descrição do combo lista os itens que o compõem")
    void descricaoListaOsFilhos() {
        Combo combo = new Combo("Combo Kids")
                .adicionar(new Lanche("Hambúrguer", 12.0))
                .adicionar(new Bebida("Suco de uva", 5.0));

        String descricao = combo.getDescricao();
        assertTrue(descricao.contains("Hambúrguer"), descricao);
        assertTrue(descricao.contains("Suco de uva"), descricao);
    }
}
