package com.fstm.jpa.controllers;

import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.services.ProduitService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "*")
public class ProduitController {

    @Autowired
    private ProduitService produitService;
    @GetMapping
    public ResponseEntity<List<Produit>> getAllProduits() {
        List<Produit> produits = produitService.getAllProduits();
        return ResponseEntity.ok(produits); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable int id) {
        try {
            Produit produit = produitService.getProduitById(id);
            return ResponseEntity.ok(produit); // 200 OK
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }


    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        Produit created = produitService.createProduit(produit);
        return ResponseEntity.status(HttpStatus.CREATED).body(created); // 201 Created
    }


    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduit(
            @PathVariable int id,
            @RequestBody Produit produit) {
        try {
            Produit updated = produitService.updateProduit(id, produit);
            return ResponseEntity.ok(updated); // 200 OK
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduit(@PathVariable int id) {
        try {
            produitService.deleteProduit(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
