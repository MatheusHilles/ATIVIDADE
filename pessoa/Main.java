package com.mycompany.pessoa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // === Criando Tutores ===
        List<Tutor> tutores = new ArrayList<>();
        tutores.add(new Tutor("Ana", "00011122233", "Rua das Flores", "99999-0001"));
        tutores.add(new Tutor("Bruno", "00011122244", "Av. Central", "99999-0002"));
        tutores.add(new Tutor("Carla", "00011122255", "Rua Azul", "99999-0003"));
        tutores.add(new Tutor("Daniel", "00011122266", "Rua Verde", "99999-0004"));
        tutores.add(new Tutor("Elaine", "00011122277", "Av. dos Pássaros", "99999-0005"));

        // === Criando Veterinários ===
        List<Veterinario> veterinarios = new ArrayList<>();
        veterinarios.add(new Veterinario("Dr. João", "12345678900", "CRMV1234", "Clínico Geral"));
        veterinarios.add(new Veterinario("Dra. Maria", "98765432100", "CRMV5678", "Cirurgia"));
        veterinarios.add(new Veterinario("Dr. Paulo", "55566677788", "CRMV9012", "Dermatologia"));

        // === Criando Animais ===
        Animal rex = new Animal("Rex", "Cachorro", 5, "Vacinado");
        Animal nina = new Animal("Nina", "Gato", 3, "Castrada");
        Animal bob = new Animal("Bob", "Cachorro", 4, "Alérgico a pulgas");
        Animal luna = new Animal("Luna", "Gato", 2, "Recém-adotada");

        // === Criando Atendimentos ===
        List<Atendimento> atendimentos = new ArrayList<>();

        atendimentos.add(new AtendimentoEmergencia(1, rex, veterinarios.get(0), LocalDateTime.now(), "Corte na pata", 200, 80));
        atendimentos.add(new AtendimentoRetorno(2, rex, veterinarios.get(0), LocalDateTime.now(), "Retorno da ferida", 200));
        atendimentos.add(new AtendimentoEmergencia(3, nina, veterinarios.get(1), LocalDateTime.now(), "Febre alta", 250, 100));
        atendimentos.add(new AtendimentoRetorno(4, nina, veterinarios.get(1), LocalDateTime.now(), "Retorno da febre", 250));

        // === Polimorfismo: lista de Pessoa ===
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.addAll(tutores);
        pessoas.addAll(veterinarios);

        System.out.println("\n=== RESUMOS DE PESSOAS ===");
        for (Pessoa p : pessoas) {
            System.out.println(p.getResumo());
            p.registrarNoSistema();
        }

        // === Polimorfismo: lista de Atendimento ===
        System.out.println("\n=== RESUMOS DE ATENDIMENTOS ===");
        for (Atendimento a : atendimentos) {
            a.registrarNoSistema();
            a.exibirResumo();
            System.out.println(a.getDescricaoPagamento());
        }
    }
}
