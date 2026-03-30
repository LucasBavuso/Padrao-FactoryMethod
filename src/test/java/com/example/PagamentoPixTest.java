package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoPixTest {

    @Test
    void deveExecutarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        assertEquals("Pagamento(pix) efetuado", pagamento.executar());
    }

    @Test
    void deveCancelarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        assertEquals("Pagamento(pix) cancelado", pagamento.cancelar());
    }

}