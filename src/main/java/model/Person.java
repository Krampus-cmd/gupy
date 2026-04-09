package model;

import java.time.LocalDate;

public class Person {
    protected String nome;
    protected LocalDate dataNascimento;

    public Person() {
        // Construtor padrão necessário para desserialização
    }

    public Person(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}