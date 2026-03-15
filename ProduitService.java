package com.fstm.jpa.services;

import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.repositories.ProduitRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService {
    @Autowired
    private ProduitRepository produitRepository;
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }
    public Produit getProduitById(int id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Produit non trouvé avec l'id : " + id));
    }
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }
    public Produit updateProduit(int id, Produit newProduit) {
        // 1. Vérifier que le produit existe
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Produit non trouvé avec l'id : " + id));

        // 2. Mettre à jour les champs
        produit.setNom(newProduit.getNom());
        produit.setPrix(newProduit.getPrix());

        // 3. Sauvegarder les modifications
        return produitRepository.save(produit);
    }
    public void deleteProduit(int id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Produit non trouvé avec l'id : " + id));

        produitRepository.delete(produit);
    }
}
