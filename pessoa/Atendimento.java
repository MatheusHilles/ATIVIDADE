package com.mycompany.pessoa;

import java.time.LocalDateTime;

public abstract class Atendimento implements Pagavel, Registravel {

    private int id;
    private Animal animal;
    private Veterinario veterinario;
    private LocalDateTime data;
    private String descricao;

    public Atendimento(int id, Animal animal, Veterinario veterinario, LocalDateTime data, String descricao) {
        this.id = id;
        this.animal = animal;
        this.veterinario = veterinario;
        this.data = data;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract double calcularValor();

    public void exibirResumo() {
        System.out.println("Atendimento nº " + id);
        System.out.println("Animal: " + animal.getNome());
        System.out.println("Veterinário: " + veterinario.getNome());
        System.out.println("Data: " + data);
        System.out.println("Descrição: " + descricao);
        System.out.println("Valor total: R$ " + calcularValor());
        System.out.println("------------------------");
    }

    @Override
    public void registrarNoSistema() {
        System.out.println("Atendimento nº " + id + " registrado com sucesso.");
    }
}
