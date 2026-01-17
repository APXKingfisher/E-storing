package com.example.estoragebackend.service;

import com.example.estoragebackend.domain.Product;
import com.example.estoragebackend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor // Automatikusan beinjektálja a repository-t
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public Product saveProduct(Product product) {
        // Itt lehetnének extra üzleti ellenőrzések
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Termék nem található ezzel az ID-val: " + id));
    }
}