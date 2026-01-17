package com.example.estoragebackend.dto.incoming;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProductCreateDto {
    @NotBlank(message = "Név kötelező")
    private String name;

    private String description;

    @NotBlank(message = "Kategória kötelező")
    private String category;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal priceNet;

    @NotNull
    @Min(0)
    @Max(100)
    private BigDecimal taxRate;

    private Integer quantity;

    private String sku;
    private String currency;
    private String packagingType;
    private LocalDate expiryDate;
}
