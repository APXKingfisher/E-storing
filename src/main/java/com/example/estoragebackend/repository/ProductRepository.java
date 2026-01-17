package com.example.estoragebackend.repository;

import com.example.estoragebackend.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Egyedi kereső: pl. kategória alapján minden aktív termék
    List<Product> findByCategoryAndIsActiveTrue(String category);

    // Keresés név alapján (részletre is)
    List<Product> findByNameContainingIgnoreCase(String name);
}