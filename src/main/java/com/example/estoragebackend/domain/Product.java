package com.example.estoragebackend.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "products", schema = "E-store")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String category;

    @Column(length = 50, unique = true)
    private String sku;

    @Column(length = 3)
    @Builder.Default
    private String currency = "HUF";

    @NotNull
    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal priceNet;

    @NotNull
    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal taxRate;


    @Column(precision = 12, scale = 2, insertable = false, updatable = false)
    @org.hibernate.annotations.Generated
    private BigDecimal priceGross;

    @Builder.Default
    private Integer quantity = 0;

    @Column(length = 50)
    private String packagingType;

    @Builder.Default
    private Boolean isActive = true;

    private LocalDate expiryDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}