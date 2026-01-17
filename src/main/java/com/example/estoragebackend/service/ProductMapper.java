package com.example.estoragebackend.service;

import com.example.estoragebackend.domain.Product;
import com.example.estoragebackend.dto.incoming.ProductCreateDto;
import com.example.estoragebackend.dto.outgoing.ProductResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductCreateDto dto) {
        if (dto == null) return null;

        return Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .priceNet(dto.getPriceNet())
                .taxRate(dto.getTaxRate())
                .quantity(dto.getQuantity() != null ? dto.getQuantity() : 0)
                .packagingType(dto.getPackagingType())
                 .sku(dto.getSku()) // Ha a CreateDto-ban is felvetted
                .isActive(true)
                .build();
    }

    public ProductResponseDto toResponseDto(Product entity) {
        if (entity == null) return null;

        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(entity.getProductId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setCategory(entity.getCategory());
        dto.setSku(entity.getSku());
        dto.setCurrency(entity.getCurrency());
        dto.setPriceNet(entity.getPriceNet());
        dto.setTaxRate(entity.getTaxRate());
        dto.setPriceGross(entity.getPriceGross());
        dto.setQuantity(entity.getQuantity());
        dto.setPackagingType(entity.getPackagingType());
        dto.setIsActive(entity.getIsActive());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setExpiryDate(entity.getExpiryDate()); // Ha van ilyen meződ az Entity-ben is

        return dto;
    }
}