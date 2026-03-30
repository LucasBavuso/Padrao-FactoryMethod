package com.example;

public class PagamentoCredito implements IPagamento {
    public String executar() {
        return "Pagamento(crédito) efetuado";
    }

    public String cancelar() {
        return "Pagamento(crédito) cancelado";
    }
}