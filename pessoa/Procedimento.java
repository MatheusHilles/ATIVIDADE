package com.mycompany.pessoa;

public class Procedimento {
    private String nome;
    private double custo;
    private String observacoes;

    public Procedimento(String nome, double custo, String observacoes) {
        this.nome = nome;
        this.custo = custo;
        this.observacoes = observacoes;
    }

    public String getNome() {
        return nome;
    }

    public double getCusto() {
        return custo;
    }

    public String getObservacoes() {
        return observacoes;
    }
}
