package com.mycompany.pessoa;

import java.time.LocalDateTime;

public class AtendimentoEmergencia extends Atendimento {

    private double valorBase;
    private double taxaEmergencia;

    public AtendimentoEmergencia(int id, Animal animal, Veterinario veterinario, LocalDateTime data, String descricao, double valorBase, double taxaEmergencia) {
        super(id, animal, veterinario, data, descricao);
        this.valorBase = valorBase;
        this.taxaEmergencia = taxaEmergencia;
    }

    @Override
    public double calcularValor() {
        return valorBase + taxaEmergencia;
    }

    @Override
    public double getValorTotal() {
        return calcularValor();
    }

    @Override
    public String getDescricaoPagamento() {
        return "Atendimento de emergência - valor total: R$ " + calcularValor();
    }
}
