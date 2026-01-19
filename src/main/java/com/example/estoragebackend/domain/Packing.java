package com.example.estoragebackend.domain;

import com.example.estoragebackend.domain.enums.PackingType;
import com.example.estoragebackend.domain.enums.UnitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "packing", schema = "E-store")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Packing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit_type")
    private UnitType unitType;

    @Enumerated(EnumType.STRING)
    @Column(name = "packing_type")
    private PackingType packingType;

    @Column(name = "quantity_unit")
    private Integer quantityUnit;

    @Column(name = "quantity_packing")
    private Integer quantityPacking;

    @OneToMany(mappedBy = "packing")
    private List<Product> products = new ArrayList<>();
}
