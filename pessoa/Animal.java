package com.mycompany.pessoa;

public class Animal {
    private String nome;
    private String especie;
    private int idade;
    private String historico;

    public Animal(String nome, String especie, int idade, String historico) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        this.historico = historico;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public int getIdade() {
        return idade;
    }

    public String getHistorico() {
        return historico;
    }

    public void adicionarHistorico(String descricao) {
        this.historico += " ; " + descricao;
    }
}
