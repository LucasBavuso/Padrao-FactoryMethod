package com.example;

public class PagamentoPix implements IPagamento{
    public String executar() {
        return "Pagamento(pix) efetuado";
    }

    public String cancelar() {
        return "Pagamento(pix) cancelado";
    }
}
