package com.example.estoragebackend.controller;

import com.example.estoragebackend.domain.Product;
import com.example.estoragebackend.dto.incoming.ProductCreateDto;
import com.example.estoragebackend.dto.outgoing.ProductResponseDto;
import com.example.estoragebackend.service.ProductMapper;
import com.example.estoragebackend.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    // Létrehozás (POST)
    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductCreateDto createDto) {
        Product productToSave = productMapper.toEntity(createDto);
        Product savedProduct = productService.saveProduct(productToSave);
        return new ResponseEntity<>(productMapper.toResponseDto(savedProduct), HttpStatus.CREATED);
    }

    // Összes lekérése (GET)
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        List<ProductResponseDto> responseList = productService.getAllProducts().stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseList);
    }

    // Egy lekérése ID alapján (GET)
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(productMapper.toResponseDto(product));
    }
}