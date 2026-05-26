package com.example.demo;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Arrays;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner executarTeste(CarroRepository carroRepo, MarcaRepository marcaRepo, AcessorioRepository acessorioRepo) {
        return (args) -> {
            // 1. Criar e salvar a Marca
            Marca ford = marcaRepo.save(new Marca("Ford"));
            
            // 2. Criar e salvar os Acessórios
            Acessorio teto = acessorioRepo.save(new Acessorio("Teto Solar"));
            Acessorio multimidia = acessorioRepo.save(new Acessorio("Central Multimídia"));

            // 3. Criar o Documento (OneToOne)
            Documento doc = new Documento("CHASSI123456789");

            // 4. Montar o Carro juntando as partes
            Carro carro = new Carro();
            carro.setModelo("Mustang");
            carro.setMarca(ford); 
            carro.setDocumento(doc); 
            carro.setAcessorios(Arrays.asList(teto, multimidia)); 

            // 5. Salvar o carro completo no banco
            carroRepo.save(carro);

            System.out.println("\n>>> PRONTINHO! TUDO FOI CRIADO E SALVO NO BANCO COM SUCESSO! <<<\n");
        };
    }
}