package com.mycompany.pessoa;

public class Tutor extends Pessoa {

    private String telefone;
    private String endereco;

    public Tutor(String nome, String cpf, String endereco, String telefone) {
        super(nome, cpf);
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String getResumo() {
        return getNome() + " é um Tutor responsável por seus animais.";
    }

    @Override
    public void registrarNoSistema() {
        System.out.println("Tutor registrado no sistema: " + getNome());
    }
}
