package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoCreditoTest {

    @Test
    void deveExecutarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Credito");
        assertEquals("Pagamento(crédito) efetuado", pagamento.executar());
    }

    @Test
    void deveCancelarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Credito");
        assertEquals("Pagamento(crédito) cancelado", pagamento.cancelar());
    }

}