package com.mycompany.pessoa;

import java.time.LocalDateTime;

public class AtendimentoRetorno extends Atendimento {

    private double valorBase;

    public AtendimentoRetorno(int id, Animal animal, Veterinario veterinario, LocalDateTime data, String descricao, double valorBase) {
        super(id, animal, veterinario, data, descricao);
        this.valorBase = valorBase;
    }

    @Override
    public double calcularValor() {
        return valorBase * 0.5;
    }

    @Override
    public double getValorTotal() {
        return calcularValor();
    }

    @Override
    public String getDescricaoPagamento() {
        return "Atendimento de retorno - valor total: R$ " + calcularValor();
    }
}
