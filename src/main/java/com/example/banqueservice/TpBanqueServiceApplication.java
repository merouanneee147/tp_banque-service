package com.example.banqueservice;

import com.example.banqueservice.entities.Compte;
import com.example.banqueservice.entities.TypeCompte;
import com.example.banqueservice.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
public class TpBanqueServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpBanqueServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            if (compteRepository.count() == 0) {
                List<Compte> comptes = List.of(
                        new Compte(null, 8271.79, new Date(), TypeCompte.EPARGNE),
                        new Compte(null, 3672.76, new Date(), TypeCompte.COURANT),
                        new Compte(null, 422.17, new Date(), TypeCompte.EPARGNE)
                );
                compteRepository.saveAll(comptes);
            }
        };
    }
}
