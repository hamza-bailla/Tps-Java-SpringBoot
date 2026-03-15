package com.fstm.jpa;

import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.repositories.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }
    @Bean
    CommandLineRunner initData(ProduitRepository produitRepository) {
        return args -> {
            // Initialisation avec quelques produits de test (si la table est vide)
            if (produitRepository.count() == 0) {
                produitRepository.save(new Produit(null, "Ordinateur portable", 8999.99));
                produitRepository.save(new Produit(null, "Souris sans fil", 149.99));
                produitRepository.save(new Produit(null, "Clavier mécanique", 399.00));
                produitRepository.save(new Produit(null, "Écran 27 pouces", 2499.99));
                produitRepository.save(new Produit(null, "Casque audio", 699.00));
                System.out.println(" Données de test insérées avec succès !");
            } else {
                System.out.println("  La base de données contient déjà des produits.");
            }
        };
    }
}
