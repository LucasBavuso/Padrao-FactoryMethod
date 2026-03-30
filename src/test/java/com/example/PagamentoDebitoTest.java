package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoDebitoTest {

    @Test
    void deveExecutarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Debito");
        assertEquals("Pagamento(débito) efetuado", pagamento.executar());
    }

    @Test
    void deveCancelarPagamento() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Debito");
        assertEquals("Pagamento(débito) cancelado", pagamento.cancelar());
    }

}