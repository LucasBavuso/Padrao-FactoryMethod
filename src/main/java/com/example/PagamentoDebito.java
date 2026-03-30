package com.example;

public class PagamentoDebito implements IPagamento {
    public String executar() {
        return "Pagamento(débito) efetuado";
    }

    public String cancelar() {
        return "Pagamento(débito) cancelado";
    }
}