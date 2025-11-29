package com.example.clientservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @org.springframework.context.annotation.Bean
    org.springframework.boot.CommandLineRunner initialiserBaseH2(
            com.example.clientservice.repositories.ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new com.example.clientservice.entities.Client(null, "Rabab SELIMANI", 23f));
            clientRepository.save(new com.example.clientservice.entities.Client(null, "Amal RAMI", 22f));
            clientRepository.save(new com.example.clientservice.entities.Client(null, "Samir SAFI", 22f));
        };
    }
}
