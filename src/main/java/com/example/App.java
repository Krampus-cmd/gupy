package com.example;

import model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.util.*;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.io.File;

public class App {

    public static void main(String[] args) {

        List<Employee> funcionarios = null;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());

            funcionarios = objectMapper.readValue(
                    new File("src/main/resources/EmployeesList.JSON"),
                    new TypeReference<List<Employee>>() {}
            );

            funcionarios.forEach(f ->
                    System.out.println(f.getNome() + " - " + f.getFuncao())
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (funcionarios == null) {
            funcionarios = new ArrayList<>();
        }

        // 3.2
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));

        System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
        printEmployee(funcionarios, dtf, nf);

        // 3.4
        funcionarios.forEach(f -> 
            f.setSalario(f.getSalario().multiply(BigDecimal.valueOf(1.10)).setScale(2, RoundingMode.HALF_UP))
        );

        System.out.println("\n--- SALÁRIOS COM AUMENTO ---");
        printEmployee(funcionarios, dtf, nf);

        // 3.5
        Map<String, List<Employee>> agrupados = funcionarios.stream()
                .collect(Collectors.groupingBy(Employee::getFuncao));

        // 3.6
        System.out.println("\n--- AGRUPADOS POR FUNÇÃO ---");
        agrupados.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao);
            lista.forEach(f -> System.out.println(" - " + f.getNome()));
        });

        // 3.8 
        System.out.println("\n--- ANIVERSARIANTES (OUTUBRO E DEZEMBRO) ---");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 ||
                             f.getDataNascimento().getMonthValue() == 12)
                .forEach(f -> System.out.println(f.getNome()));

        // 3.9
        Employee maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Employee::getDataNascimento))
                .get();

        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();

        System.out.println("\n--- MAIS VELHO ---");
        System.out.println(maisVelho.getNome() + " - " + idade + " anos");

        // 3.10
        System.out.println("\n--- ORDEM ALFABÉTICA ---");
        funcionarios.stream()
                .sorted(Comparator.comparing(Employee::getNome))
                .forEach(f -> System.out.println(f.getNome()));

        // 3.11
        BigDecimal total = funcionarios.stream()
                .map(Employee::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n--- TOTAL SALÁRIOS ---");
        System.out.println(nf.format(total));

        // 3.12
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\n--- SALÁRIOS MÍNIMOS ---");
        funcionarios.forEach(f -> {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtd + " salários mínimos");
        });
    }

    private static void printEmployee(List<Employee> funcionarios,
                                      DateTimeFormatter dtf,
                                      NumberFormat nf) {

        funcionarios.forEach(f -> {
            System.out.println(
                    "Nome: " + f.getNome() +
                    " | Data Nasc: " + f.getDataNascimento().format(dtf) +
                    " | Salário: " + nf.format(f.getSalario()) +
                    " | Função: " + f.getFuncao()
            );
        });
    }
}