package com.mycompany.pessoa;

public class Veterinario extends Pessoa {

    private String crmv;
    private String especialidade;

    public Veterinario(String nome, String cpf, String crmv, String especialidade) {
        super(nome, cpf);
        this.crmv = crmv;
        this.especialidade = especialidade;
    }

    public String getCrmv() {
        return crmv;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String getResumo() {
        return getNome() + " é um veterinário especializado em " + especialidade + ".";
    }

    @Override
    public void registrarNoSistema() {
        System.out.println("Veterinário registrado com CRMV válido: " + crmv);
    }
}
