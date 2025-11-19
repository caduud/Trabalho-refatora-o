package com.padaria.estoque.model.entidade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void testConstrutorEGetters() {
        Produto p = new Produto(1, "Pão Francês", 0.50, 100, 1);

        assertEquals(1, p.getId());
        assertEquals("Pão Francês", p.getNome());
        assertEquals(0.50, p.getPreco());
        assertEquals(100, p.getQuantidade());
        assertEquals(1, p.getIdFornecedor());
    }

    @Test
    void testToString() {
        Produto p = new Produto(1, "Bolo de Chocolate", 25.0, 5, 2);
        String resultado = p.toString();

        assertEquals("Bolo de Chocolate (Qtd: 5)", resultado);
}
}