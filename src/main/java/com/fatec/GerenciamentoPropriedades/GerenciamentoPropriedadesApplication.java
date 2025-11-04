package com.fatec.GerenciamentoPropriedades;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GerenciamentoPropriedadesApplication {

    public static void main(String[] args) {
        System.out.println("Iniciando aplicação...");
        SpringApplication.run(GerenciamentoPropriedadesApplication.class, args);
        System.out.println("Aplicação iniciada!");
    }
}
