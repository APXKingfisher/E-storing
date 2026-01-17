package com.example.estoragebackend.dto.outgoing;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
public class ProductResponseDto {
    private Long productId;
    private String name;
    private String description;
    private String category;
    private String sku;
    private String currency;
    private BigDecimal priceNet;
    private BigDecimal taxRate;
    private BigDecimal priceGross;
    private Integer quantity;
    private String packagingType;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDate expiryDate;
}